const baseUrl = "http://localhost:8080/api/v1/item";

$(document).ready(function () {

    // Load all items when page opens
    loadItems();

    // Initially, Save button works for saving a new item
    $("#saveBtn").click(saveItem);

});

// ================= SHOW ALERT =================
function showMessage(msg, type) {
    // type: "success" or "error"
    if (type === "success") {
        alert("✅ " + msg);
    } else if (type === "error") {
        alert("❌ " + msg);
    } else {
        alert(msg);
    }
}

// ================= SAVE ITEM =================
function saveItem() {

    let item = {
        id: $("#id").val(),
        name: $("#name").val(),
        price: parseFloat($("#price").val()),
        quantity: parseInt($("#quantity").val())
    };

    // FRONTEND VALIDATION
    if (!item.id || !item.name || !item.price || !item.quantity) {
        showMessage("Please fill all fields!", "error");
        return;
    }

    if (item.price <= 0) {
        showMessage("Price must be greater than 0!", "error");
        return;
    }

    if (item.quantity < 0) {
        showMessage("Quantity cannot be negative!", "error");
        return;
    }

    $.ajax({
        url: baseUrl,
        method: "POST",
        contentType: "application/json",
        data: JSON.stringify(item),

        success: function (res) {
            showMessage(res.message, "success");
            loadItems();
            clearFields();
        },

        error: function (err) {
            if (err.responseJSON && err.responseJSON.message) {
                showMessage(err.responseJSON.message, "error"); // backend validation
            } else {
                showMessage("Item not saved. Try again!", "error");
            }
            console.log(err);
        }
    });
}

// ================= LOAD ITEMS =================
function loadItems() {

    $.ajax({
        url: baseUrl,
        method: "GET",

        success: function (res) {
            $("#itemTableBody").empty();

            let items = res.data; // important for APIResponse

            for (let item of items) {
                let row = `
                    <tr>
                        <td>${item.id}</td>
                        <td>${item.name}</td>
                        <td>${item.price}</td>
                        <td>${item.quantity}</td>
                        <td>
                            <button class="updateBtn">Update</button>
                            <button class="deleteBtn">Delete</button>
                        </td>
                    </tr>
                `;
                $("#itemTableBody").append(row);
            }

            bindButtons();
        },

        error: function (err) {
            showMessage("Error Loading Items!", "error");
            console.log(err);
        }
    });
}

// ================= BIND BUTTONS =================
function bindButtons() {

    // UPDATE BUTTON → fill input fields for editing
    $(".updateBtn").off().click(function () {

        let row = $(this).closest("tr");

        let id = row.children().eq(0).text();
        let name = row.children().eq(1).text();
        let price = row.children().eq(2).text();
        let quantity = row.children().eq(3).text();

        $("#id").val(id).prop("disabled", true);
        $("#name").val(name);
        $("#price").val(price);
        $("#quantity").val(quantity);

        $("#saveBtn").text("Update Item").off().click(function () {

            let updatedItem = {
                id: $("#id").val(),
                name: $("#name").val(),
                price: parseFloat($("#price").val()),
                quantity: parseInt($("#quantity").val())
            };

            if (!updatedItem.name || !updatedItem.price || !updatedItem.quantity) {
                showMessage("Name, Price & Quantity cannot be empty!", "error");
                return;
            }

            if (updatedItem.price <= 0) {
                showMessage("Price must be greater than 0!", "error");
                return;
            }

            if (updatedItem.quantity < 0) {
                showMessage("Quantity cannot be negative!", "error");
                return;
            }

            $.ajax({
                url: baseUrl,
                method: "PUT",
                contentType: "application/json",
                data: JSON.stringify(updatedItem),

                success: function (res) {
                    showMessage(res.message, "success");
                    loadItems();
                    clearFields();
                    $("#saveBtn").text("Save Item").off().click(saveItem);
                    $("#id").prop("disabled", false);
                },

                error: function (err) {
                    if (err.responseJSON && err.responseJSON.message) {
                        showMessage(err.responseJSON.message, "error");
                    } else {
                        showMessage("Item not updated. Try again!", "error");
                    }
                    console.log(err);
                }
            });
        });
    });

    // DELETE BUTTON
    $(".deleteBtn").off().click(function () {

        let row = $(this).closest("tr");
        let id = row.children().eq(0).text();

        if (!confirm("Are you sure you want to delete this item?")) return;

        $.ajax({
            url: baseUrl + "/" + id,
            method: "DELETE",

            success: function (res) {
                showMessage(res.message, "success");
                loadItems();
            },

            error: function (err) {
                if (err.responseJSON && err.responseJSON.message) {
                    showMessage(err.responseJSON.message, "error");
                } else {
                    showMessage("Item not deleted. Try again!", "error");
                }
                console.log(err);
            }
        });
    });
}

// ================= CLEAR FIELDS =================
function clearFields() {
    $("#id").val("").prop("disabled", false);
    $("#name").val("");
    $("#price").val("");
    $("#quantity").val("");
}
