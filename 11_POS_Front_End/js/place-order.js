const baseCustomerUrl = "http://localhost:8080/api/v1/customer";
const baseItemUrl = "http://localhost:8080/api/v1/item";
const baseOrderUrl = "http://localhost:8080/api/v1/order";

let cart = [];
let itemsData = {};

$(document).ready(function () {
    loadCustomers();
    loadItems();

    $("#itemSelect").change(onItemSelect);
    $("#addToCartBtn").click(addToCart);
    $("#placeOrderBtn").click(placeOrder);
    $("#backBtn").click(() => window.location.href = "../index.html");
});

function loadCustomers() {
    $.get(baseCustomerUrl, res => {
        const customers = res.data || [];
        const select = $("#customerSelect");
        select.empty().append('<option value="">Select Customer</option>');
        customers.forEach(c => select.append(`<option value="${c.id}">${c.id} - ${c.name}</option>`));
    }).fail(() => alert("Error loading customers"));
}

function loadItems() {
    $.get(baseItemUrl, res => {
        const items = res.data || [];
        const select = $("#itemSelect");
        select.empty().append('<option value="">Select Item</option>');
        items.forEach(i => {
            itemsData[i.id] = { name: i.name, price: parseFloat(i.price), stock: parseInt(i.quantity) };
            select.append(`<option value="${i.id}">${i.id} - ${i.name}</option>`);
        });
    }).fail(() => alert("Error loading items"));
}

function onItemSelect() {
    const itemId = $("#itemSelect").val();
    $("#itemName").val(itemId && itemsData[itemId] ? itemsData[itemId].name : "");
}

function addToCart() {
    const itemId = $("#itemSelect").val();
    const qty = parseInt($("#quantity").val());
    if (!itemId) return alert("Select an item");
    if (!qty || qty <= 0) return alert("Enter a valid quantity");

    const item = itemsData[itemId];
    if (!item) return alert("Item not found");
    if (qty > item.stock) return alert("Not enough stock");

    const existing = cart.find(i => i.id === itemId);
    if (existing) {
        if (existing.qty + qty > item.stock) return alert("Exceeds stock");
        existing.qty += qty;
        existing.total = existing.qty * existing.price;
    } else {
        cart.push({ id: itemId, name: item.name, qty: qty, price: item.price, total: item.price * qty });
    }

    renderCart();
    $("#quantity").val("");
}

function renderCart() {
    const tbody = $("#orderTableBody");
    tbody.empty();
    let grandTotal = 0;
    cart.forEach(item => {
        grandTotal += item.total;
        tbody.append(`<tr>
            <td>${item.id}</td>
            <td>${item.name}</td>
            <td>${item.qty}</td>
            <td>${item.price.toFixed(2)}</td>
            <td>${item.total.toFixed(2)}</td>
        </tr>`);
    });
    $("#grandTotal").text(`Grand Total: Rs. ${grandTotal.toFixed(2)}`);
}

function placeOrder() {
    const orderId = $("#orderId").val().trim();
    const customerId = $("#customerSelect").val();
    if (!orderId) return alert("Enter order ID");
    if (!customerId) return alert("Select customer");
    if (cart.length === 0) return alert("Cart is empty");

    const orderPayload = {
        orderId: orderId,
        customerId: customerId,
        orderDetails: cart.map(i => ({
            itemId: i.id,
            quantity: i.qty,
            price: i.price
        }))
    };

    console.log("Sending order:", orderPayload);

    $.ajax({
        url: baseOrderUrl,
        method: "POST",
        contentType: "application/json",
        data: JSON.stringify(orderPayload),
        success: res => {
            alert("Order Placed Successfully!");
            $("#orderIdDisplay").text(orderId);
            cart = [];
            renderCart();
            $("#customerSelect").val("");
            $("#itemSelect").val("");
            $("#itemName").val("");
            $("#quantity").val("");
            $("#orderId").val("");
            loadItems();
        },
        error: xhr => {
            const msg = xhr.responseJSON?.message || xhr.responseText || "Error placing order";
            alert( msg);
            console.error(xhr);
        }
    });
}
