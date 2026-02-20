const baseUrl = "http://localhost:8080/api/v1/customer";

$(document).ready(function () {

    // Load all customers when page loads
    loadCustomers();

    // Save button initially works for new customer
    $("#saveBtn").click(saveCustomer);
});

// ================= SHOW MESSAGE =================
function showMessage(msg, type) {
    // type: "success" or "error"
    if(type === "success") {
        alert("✅ " + msg);
    } else if(type === "error") {
        alert("❌ " + msg);
    } else {
        alert(msg);
    }
}

// ================= SAVE =================
function saveCustomer() {

    let customer = {
        id: $("#cid").val(),
        name: $("#name").val(),
        address: $("#address").val()
    };

    // FRONTEND VALIDATION
    if (!customer.id || !customer.name || !customer.address) {
        showMessage("Please fill all fields!", "error");
        return;
    }

    $.ajax({
        url: baseUrl,
        method: "POST",
        contentType: "application/json",
        data: JSON.stringify(customer),

        success: function (res) {
            showMessage(res.message, "success");
            loadCustomers();
            clearFields();
        },

        error: function (err) {
            if (err.responseJSON && err.responseJSON.message) {
                showMessage(err.responseJSON.message, "error"); // backend validation
            } else {
                showMessage("Customer not saved. Try again!", "error");
            }
            console.log(err);
        }
    });
}

// ================= LOAD =================
function loadCustomers() {

    $.ajax({
        url: baseUrl,
        method: "GET",

        success: function (res) {
            $("#customerTableBody").empty();

            let customers = res.data;   // ✅ important

            for (let customer of customers) {

                let row = `
                    <tr>
                        <td>${customer.id}</td>
                        <td>${customer.name}</td>
                        <td>${customer.address}</td>
                        <td>
                            <button class="updateBtn">Update</button>
                            <button class="deleteBtn">Delete</button>
                        </td>
                    </tr>
                `;

                $("#customerTableBody").append(row);
            }

            bindButtons();
        },

        error: function (err) {
            showMessage("Error loading customers!", "error");
            console.log(err);
        }
    });
}

// ================= BIND BUTTONS =================
function bindButtons() {

    // UPDATE BUTTON
    $(".updateBtn").off().click(function () {

        let row = $(this).closest("tr");

        let id = row.children().eq(0).text();
        let name = row.children().eq(1).text();
        let address = row.children().eq(2).text();

        $("#cid").val(id).prop("disabled", true);
        $("#name").val(name);
        $("#address").val(address);

        $("#saveBtn").text("Update Customer").off().click(function () {

            let updatedCustomer = {
                id: $("#cid").val(),
                name: $("#name").val(),
                address: $("#address").val()
            };

            if (!updatedCustomer.name || !updatedCustomer.address) {
                showMessage("Name & Address cannot be empty!", "error");
                return;
            }

            $.ajax({
                url: baseUrl,
                method: "PUT",
                contentType: "application/json",
                data: JSON.stringify(updatedCustomer),

                success: function (res) {
                    showMessage(res.message, "success");
                    loadCustomers();
                    clearFields();
                    $("#saveBtn").text("Save Customer").off().click(saveCustomer);
                },

                error: function (err) {
                    if (err.responseJSON && err.responseJSON.message) {
                        showMessage(err.responseJSON.message, "error"); // backend validation
                    } else {
                        showMessage("Customer not updated. Try again!", "error");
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

        if(!confirm("Are you sure you want to delete this customer?")) return;

        $.ajax({
            url: baseUrl + "/" + id,
            method: "DELETE",

            success: function (res) {
                showMessage(res.message, "success");
                loadCustomers();
            },

            error: function (err) {
                if (err.responseJSON && err.responseJSON.message) {
                    showMessage(err.responseJSON.message, "error");
                } else {
                    showMessage("Customer not deleted. Try again!", "error");
                }
                console.log(err);
            }
        });
    });
}

// ================= CLEAR =================
function clearFields() {
    $("#cid").val("").prop("disabled", false);
    $("#name").val("");
    $("#address").val("");
}
