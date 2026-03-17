const BASE_URL = "http://localhost:8080";

// REGISTER
function register() {
    fetch(BASE_URL + "/api/auth/register", {
        method: "POST",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify({
            name: name.value,
            email: email.value,
            password: password.value,
            phone: phone.value
        })
    })
    .then(res => res.text())
    .then(data => {
        alert(data);
        window.location.href = "login.html";
    });
}

// LOGIN
function login() {
    fetch(BASE_URL + "/api/auth/login", {
        method: "POST",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify({
            email: email.value,
            password: password.value
        })
    })
    .then(res => res.json())
    .then(user => {
        console.log(user);
        localStorage.setItem("userId", user.id);
        window.location.href = "profile.html";
    });
}

// LOAD PROFILE
if (window.location.pathname.includes("profile.html")) {
    let userId = localStorage.getItem("userId");

    fetch(BASE_URL + "/api/profile/" + userId)
        .then(res => res.json())
        .then(user => {
            console.log(user);
            document.getElementById("name").innerText = user.name;
            document.getElementById("email").innerText = user.email;
            document.getElementById("phone").innerText = user.phone;
        });
}

// UPDATE PROFILE
function updateProfile() {
    let userId = localStorage.getItem("userId");
    console.log("User ID:", userId);

    fetch(BASE_URL + "/api/profile/update/" + userId, {
        method: "PUT",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify({
            name:document.getElementById("name").value,
            email:document.getElementById("email").value,
            phone:document.getElementById("phone").value,
        })
    })
    .then(res => res.text())
    .then(msg => alert(msg));
}

function goToPayment() {
    window.location.href = "payment.html";
}

function viewHistory() {
    window.location.href = "history.html";
}

function goToUpdate() {
    window.location.href = "update-profile.html";
}

function logout() {
    localStorage.clear();
    window.location.href = "login.html";
}

// PAYMENT HISTORY
// if (window.location.pathname.includes("history.html")) {
//     let userId = localStorage.getItem("userId");

//     fetch(BASE_URL + "/api/payment/history/" + userId)
//         .then(res => res.json())
//         .then(payments => {
//             let list = document.getElementById("historyList");

//             payments.forEach(p => {
//                 let li = document.createElement("li");
//                 li.innerText = "Amount: ₹" + p.amount + " | Status: " + p.status;
//                 list.appendChild(li);
//             });
//         });
// }
function loadPaymentHistory() {
    let userId = localStorage.getItem("userId");

    fetch("http://localhost:8080/api/payment/history/" + userId)
        .then(res => res.json())
        .then(payments => {
            let table = document.getElementById("historyTable");

            payments.forEach(p => {
                let row = table.insertRow();

                row.insertCell(0).innerText = p.paymentId;
                row.insertCell(1).innerText = "₹ " + p.amount;
                row.insertCell(2).innerText = p.status;
                row.insertCell(3).innerText = new Date(p.date).toLocaleString();
            });
        });
}