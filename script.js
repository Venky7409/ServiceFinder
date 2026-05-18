// ================= SERVICES =================
const services = [
  { name: "House Cleaning", price: 40 },
  { name: "Kitchen Cleaning", price: 60 },
  { name: "Window Cleaning", price: 55 },
  { name: "Plumbing Service", price: 80 },
  { name: "Laundry Service", price: 70 }
];

// ================= LOGIN CHECK =================
let user = JSON.parse(localStorage.getItem("user"));
if (!user || !user.username) {
  alert("Please login first!");
  window.location.href = "login.html";
}

// ================= LOAD BOOKINGS =================
let bookings = JSON.parse(localStorage.getItem("bookings")) || [];

// ================= ADD SELECTED SERVICE AFTER LOGIN =================
let selected = localStorage.getItem("selectedService");

if (selected) {

  bookings.push({
    name: selected,
    price: 50,
    slot: "9:00 AM",
    status: "Pending"
  });

  localStorage.setItem("bookings", JSON.stringify(bookings));
  localStorage.removeItem("selectedService");
}

// ================= DISPLAY BOOKINGS =================
function displayBookings() {

  let container = document.getElementById("bookings");
  if (!container) return;

  bookings = JSON.parse(localStorage.getItem("bookings")) || [];

  container.innerHTML = "";

  let total = bookings.length;
  let paid = 0;
  let totalMoney = 0;

  bookings.forEach((b, index) => {

    if (b.status === "Paid") {
      paid++;
      totalMoney += b.price;
    }

    container.innerHTML += `
      <div class="booking-card">
        <h4>${b.name}</h4>
        <p>Price: $${b.price}</p>
        <p>Slot: ${b.slot}</p>

        <p style="color:${b.status === 'Paid' ? 'green' : 'orange'};">
          ${b.status}
        </p>

        ${
          b.status === "Pending"
          ? `<button onclick="startPayment(${index})">Make Payment</button>`
          : `<span style="color:green;">✔ Paid</span>`
        }

        <button onclick="cancelBooking(${index})">Cancel</button>
      </div>
    `;
  });

  document.getElementById("totalBookings").innerText = total;
  document.getElementById("paidBookings").innerText = paid;
  document.getElementById("pendingBookings").innerText = total - paid;
  document.getElementById("totalSpent").innerText = "$" + totalMoney;
}

// ================= CANCEL =================
function cancelBooking(index) {
  bookings.splice(index, 1);
  localStorage.setItem("bookings", JSON.stringify(bookings));
  displayBookings();
}

// ================= PAYMENT =================
let paymentIndex = null;
let timer;

function startPayment(index) {
  paymentIndex = index;
  document.getElementById("paymentModal").style.display = "block";
  document.getElementById("qrSection").style.display = "none";
}

// SHOW QR
function showQR() {

  document.getElementById("qrSection").style.display = "block";

  let time = 30;
  document.getElementById("timer").innerText = time;

  clearInterval(timer);

  timer = setInterval(() => {
    time--;
    document.getElementById("timer").innerText = time;

    if (time <= 0) {
      clearInterval(timer);
      alert("QR expired!");
      closePaymentModal();
    }
  }, 1000);
}

// PAYMENT DONE
function confirmPayment() {

  clearInterval(timer);

  bookings[paymentIndex].status = "Paid";

  localStorage.setItem("bookings", JSON.stringify(bookings));

  alert("Payment Successful!");

  closePaymentModal();
  displayBookings();
  displayHistory();
}

// CASH
function cashOnDelivery() {

  bookings[paymentIndex].status = "Paid";

  localStorage.setItem("bookings", JSON.stringify(bookings));

  alert("Cash payment selected!");

  closePaymentModal();
  displayBookings();
  displayHistory();
}

// CLOSE MODAL
function closePaymentModal() {
  clearInterval(timer);
  document.getElementById("paymentModal").style.display = "none";
}

// ================= HISTORY =================
function displayHistory() {

  let bookings = JSON.parse(localStorage.getItem("bookings")) || [];
  let container = document.getElementById("historyList");

  if (!container) return;

  container.innerHTML = "";

  bookings.forEach(b => {
    if (b.status === "Paid") {
      container.innerHTML += `
        <div class="booking-card">
          <h4>${b.name}</h4>
          <p>${b.slot}</p>
          <p style="color:green;">✔ Completed</p>
        </div>
      `;
    }
  });
}

// ================= REVIEWS =================
let selectedRating = 0;

function rate(num) {
  selectedRating = num;

  const stars = document.querySelectorAll("#stars span");

  stars.forEach((star, index) => {
    star.style.color = index < num ? "gold" : "gray";
  });
}

function submitReview() {

  let text = document.getElementById("reviewText").value;

  if (!selectedRating || text === "") {
    alert("Please give rating and review");
    return;
  }

  let reviews = JSON.parse(localStorage.getItem("reviews")) || [];

  reviews.push({
    rating: selectedRating,
    text: text
  });

  localStorage.setItem("reviews", JSON.stringify(reviews));

  displayReviews();
}

function displayReviews() {

  let reviews = JSON.parse(localStorage.getItem("reviews")) || [];
  let container = document.getElementById("reviewsList");

  if (!container) return;

  container.innerHTML = "";

  reviews.forEach(r => {
    container.innerHTML += `
      <div class="booking-card">
        <p>${"⭐".repeat(r.rating)}</p>
        <p>${r.text}</p>
      </div>
    `;
  });
}

// ================= INIT =================
displayBookings();
displayHistory();
displayReviews();