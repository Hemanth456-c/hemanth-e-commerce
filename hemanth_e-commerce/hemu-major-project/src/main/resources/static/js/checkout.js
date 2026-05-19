/**
 * Checkout simulation with client-side form validation and order API.
 */
document.addEventListener('DOMContentLoaded', () => {
    const emptyEl = document.getElementById('checkoutEmpty');
    const formWrap = document.getElementById('checkoutFormWrap');
    const form = document.getElementById('checkoutForm');
    const itemsList = document.getElementById('checkoutItemsList');
    const totalEl = document.getElementById('checkoutTotal');

    function renderSummary() {
        const items = Cart.getItems();
        if (items.length === 0) {
            emptyEl.classList.remove('hidden');
            formWrap.classList.add('hidden');
            return;
        }
        emptyEl.classList.add('hidden');
        formWrap.classList.remove('hidden');
        itemsList.innerHTML = items
            .map(
                (i) =>
                    `<li><span>${i.name} × ${i.quantity}</span><span>${Cart.formatMoney(i.price * i.quantity)}</span></li>`
            )
            .join('');
        totalEl.textContent = Cart.formatMoney(Cart.getTotal());
    }

    function clearErrors() {
        form.querySelectorAll('.field-error').forEach((el) => (el.textContent = ''));
        form.querySelectorAll('.invalid').forEach((el) => el.classList.remove('invalid'));
    }

    function setError(fieldName, message) {
        const input = form.querySelector(`[name="${fieldName}"], #${fieldName}`);
        const err = form.querySelector(`[data-for="${fieldName}"]`);
        if (input) input.classList.add('invalid');
        if (err) err.textContent = message;
    }

    function validate() {
        clearErrors();
        let valid = true;

        const name = form.customerName.value.trim();
        if (name.length < 2) {
            setError('customerName', 'Enter your full name (min 2 characters).');
            valid = false;
        }

        const email = form.email.value.trim();
        const emailRe = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
        if (!emailRe.test(email)) {
            setError('email', 'Enter a valid email address.');
            valid = false;
        }

        const address = form.address.value.trim();
        if (address.length < 5) {
            setError('address', 'Enter a complete street address.');
            valid = false;
        }

        const city = form.city.value.trim();
        if (!city) {
            setError('city', 'City is required.');
            valid = false;
        }

        const zip = form.zipCode.value.trim();
        if (!/^\d{5,10}$/.test(zip)) {
            setError('zipCode', 'ZIP must be 5–10 digits.');
            valid = false;
        }

        const card = document.getElementById('cardNumber').value.replace(/\s/g, '');
        if (card && (card.length < 13 || !/^\d+$/.test(card))) {
            setError('cardNumber', 'Enter a valid test card number or leave blank.');
            valid = false;
        }

        return valid;
    }

    form.addEventListener('submit', async (e) => {
        e.preventDefault();
        if (!validate()) return;

        const items = Cart.getItems();
        if (items.length === 0) {
            alert('Your cart is empty.');
            return;
        }

        const btn = document.getElementById('placeOrderBtn');
        btn.disabled = true;
        btn.textContent = 'Processing…';

        const payload = {
            customerName: form.customerName.value.trim(),
            email: form.email.value.trim(),
            address: form.address.value.trim(),
            city: form.city.value.trim(),
            zipCode: form.zipCode.value.trim(),
            totalAmount: Cart.getTotal(),
            items: items.map((i) => ({
                productId: Number(i.id),
                name: i.name,
                quantity: i.quantity,
                unitPrice: i.price
            }))
        };

        try {
            const res = await fetch('/api/orders', {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(payload)
            });
            const data = await res.json();
            if (!res.ok || !data.success) {
                alert(data.message || 'Could not place order. Please try again.');
                return;
            }
            Cart.clear();
            window.location.href = '/order-success?orderId=' + data.orderId;
        } catch {
            alert('Network error. Is the server running?');
        } finally {
            btn.disabled = false;
            btn.textContent = 'Place Order';
        }
    });

    window.addEventListener('cartUpdated', renderSummary);
    renderSummary();
});
