/**
 * Cart page — DOM rendering and quantity controls.
 */
document.addEventListener('DOMContentLoaded', () => {
    const emptyEl = document.getElementById('cartEmpty');
    const contentEl = document.getElementById('cartContent');
    const listEl = document.getElementById('cartItemsList');
    const countEl = document.getElementById('summaryItemCount');
    const totalEl = document.getElementById('summaryTotal');
    const clearBtn = document.getElementById('clearCartBtn');

    function render() {
        const items = Cart.getItems();

        if (items.length === 0) {
            emptyEl.classList.remove('hidden');
            contentEl.classList.add('hidden');
            return;
        }

        emptyEl.classList.add('hidden');
        contentEl.classList.remove('hidden');
        listEl.innerHTML = '';

        items.forEach((item) => {
            const row = document.createElement('article');
            row.className = 'cart-item';
            row.innerHTML = `
                <img src="${escapeHtml(item.image)}" alt="${escapeHtml(item.name)}"/>
                <div class="cart-item-info">
                    <h3>${escapeHtml(item.name)}</h3>
                    <p class="cart-item-price">${Cart.formatMoney(item.price)} each</p>
                </div>
                <div class="cart-item-actions">
                    <div class="qty-controls">
                        <button type="button" data-action="dec" data-id="${item.id}" aria-label="Decrease">−</button>
                        <span>${item.quantity}</span>
                        <button type="button" data-action="inc" data-id="${item.id}" aria-label="Increase">+</button>
                    </div>
                    <strong>${Cart.formatMoney(item.price * item.quantity)}</strong>
                    <button type="button" class="btn btn-ghost btn-sm" data-action="remove" data-id="${item.id}">Remove</button>
                </div>
            `;
            listEl.appendChild(row);
        });

        countEl.textContent = Cart.getItemCount();
        totalEl.textContent = Cart.formatMoney(Cart.getTotal());

        listEl.querySelectorAll('[data-action]').forEach((btn) => {
            btn.addEventListener('click', () => {
                const id = btn.dataset.id;
                const item = Cart.getItems().find((i) => i.id === id);
                if (!item) return;

                if (btn.dataset.action === 'inc') {
                    Cart.setQuantity(id, item.quantity + 1);
                } else if (btn.dataset.action === 'dec') {
                    Cart.setQuantity(id, item.quantity - 1);
                } else if (btn.dataset.action === 'remove') {
                    Cart.removeItem(id);
                }
                render();
            });
        });
    }

    function escapeHtml(str) {
        const div = document.createElement('div');
        div.textContent = str;
        return div.innerHTML;
    }

    clearBtn.addEventListener('click', () => {
        if (confirm('Clear all items from your cart?')) {
            Cart.clear();
            render();
        }
    });

    window.addEventListener('cartUpdated', render);
    render();
});
