const API = window.location.port === "5500" || window.location.protocol === "file:" ? "http://localhost:8080/api" : "/api";
const colorGrid = document.getElementById("colorGrid");
const colorSelect = document.getElementById("colorSelect");
const form = document.getElementById("bookingForm");
const message = document.getElementById("formMessage");
const totalPrice = document.getElementById("totalPrice");
const quantityInput = form.elements.quantity;
let colors = [];

const money = value => "₹" + Number(value || 0).toLocaleString("en-IN");

async function loadColors() {
  try {
    const response = await fetch(`${API}/colors`);
    if (!response.ok) throw new Error("Could not load colors");
    colors = await response.json();
    renderColors();
  } catch (error) {
    colorGrid.innerHTML = `<p class="loading">Could not connect to the shop server. Start Docker or the Spring Boot backend, then refresh.</p>`;
  }
}
function renderColors() {
  colorGrid.innerHTML = colors.map(color => `
    <article class="color-card">
      <div class="color-visual" style="background:${color.hexCode}">
        <span class="color-code">${color.code}</span><div class="color-swatch" style="background:${color.hexCode}"></div>
      </div>
      <div class="color-info"><div class="color-info-top"><h3>${escapeHtml(color.name)}</h3><span class="color-price">${money(color.price)}</span></div>
        <p>${escapeHtml(color.shade)} · ${escapeHtml(color.description)}</p>
      </div>
      <button type="button" data-color-id="${color.id}">Book this shade <span>↗</span></button>
    </article>`).join("");
  colorSelect.innerHTML = `<option value="">Select your shade</option>` + colors.map(c => `<option value="${c.id}">${escapeHtml(c.name)} — ${money(c.price)}</option>`).join("");
  colorGrid.querySelectorAll("button[data-color-id]").forEach(button => button.addEventListener("click", () => {
    colorSelect.value = button.dataset.colorId; updateTotal(); document.getElementById("booking").scrollIntoView({behavior:"smooth"});
  }));
}
function escapeHtml(value) {
  return String(value ?? "").replace(/[&<>"']/g, char => ({"&":"&amp;","<":"&lt;",">":"&gt;",'"':"&quot;","'":"&#39;"}[char]));
}
function updateTotal() {
  const selected = colors.find(c => String(c.id) === colorSelect.value);
  totalPrice.textContent = selected ? money(selected.price * Math.max(1, Number(quantityInput.value || 1))) : "₹0";
}
colorSelect.addEventListener("change", updateTotal);
quantityInput.addEventListener("input", updateTotal);

const today = new Date();
const localToday = new Date(today.getTime() - today.getTimezoneOffset() * 60000).toISOString().slice(0,10);
document.getElementById("bookingDate").min = localToday;
document.getElementById("bookingDate").value = localToday;

form.addEventListener("submit", async event => {
  event.preventDefault();
  message.className = "form-message";
  message.textContent = "Submitting your booking…";
  const data = new FormData(form);
  const payload = {
    customerName: data.get("customerName").trim(),
    phone: data.get("phone").trim(),
    email: data.get("email").trim(),
    colorId: Number(data.get("colorId")),
    quantity: Number(data.get("quantity")),
    address: data.get("address").trim(),
    bookingDate: data.get("bookingDate"),
    notes: data.get("notes").trim()
  };
  try {
    const response = await fetch(`${API}/bookings`, {
      method: "POST", headers: {"Content-Type":"application/json"}, body: JSON.stringify(payload)
    });
    const result = await response.json().catch(() => ({}));
    if (!response.ok) throw new Error(result.message || result.detail || "Booking failed. Check the entered details.");
    message.className = "form-message success";
    message.textContent = `Booking confirmed! Your booking ID is #${result.bookingId}. Total: ${money(result.totalPrice)}.`;
    form.reset();
    document.getElementById("bookingDate").value = localToday;
    updateTotal();
  } catch (error) {
    message.className = "form-message error";
    message.textContent = error.message || "Server connection failed. Please try again.";
  }
});
loadColors();
