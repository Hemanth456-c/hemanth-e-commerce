/**
 * Shopping cart with LocalStorage persistence (PRD requirement).
 */
const Cart = (function () {
    const STORAGE_KEY = 'shopease_cart';

    function load() {
        try {
            const raw = localStorage.getItem(STORAGE_KEY);
            return raw ? JSON.parse(raw) : [];
        } catch {
            return [];
        }
    }

    function save(items) {
        localStorage.setItem(STORAGE_KEY, JSON.stringify(items));
        updateBadge();
        window.dispatchEvent(new CustomEvent('cartUpdated', { detail: items }));
    }

    function findIndex(items, id) {
        return items.findIndex((i) => String(i.id) === String(id));
    }

    function addItem(product) {
        const items = load();
        const idx = findIndex(items, product.id);
        if (idx >= 0) {
            items[idx].quantity += 1;
        } else {
            items.push({
                id: String(product.id),
                name: product.name,
                price: Number(product.price),
                image: product.image,
                quantity: 1
            });
        }
        save(items);
    }

    function setQuantity(id, quantity) {
        const items = load();
        const idx = findIndex(items, id);
        if (idx < 0) return;
        if (quantity <= 0) {
            items.splice(idx, 1);
        } else {
            items[idx].quantity = quantity;
        }
        save(items);
    }

    function removeItem(id) {
        const items = load().filter((i) => String(i.id) !== String(id));
        save(items);
    }

    function clear() {
        save([]);
    }

    function getItems() {
        return load();
    }

    function getItemCount() {
        return load().reduce((sum, i) => sum + i.quantity, 0);
    }

    function getTotal() {
        return load().reduce((sum, i) => sum + i.price * i.quantity, 0);
    }

    function formatMoney(amount) {
        return '$' + amount.toFixed(2);
    }

    function updateBadge() {
        const badge = document.getElementById('navCartCount');
        if (badge) {
            badge.textContent = getItemCount();
        }
    }

    let toastTimer;
    function showToast(message) {
        let el = document.querySelector('.cart-toast');
        if (!el) {
            el = document.createElement('div');
            el.className = 'cart-toast';
            document.body.appendChild(el);
        }
        el.textContent = message;
        clearTimeout(toastTimer);
        toastTimer = setTimeout(() => el.remove(), 2500);
    }

    updateBadge();

    return {
        addItem,
        setQuantity,
        removeItem,
        clear,
        getItems,
        getItemCount,
        getTotal,
        formatMoney,
        updateBadge,
        showToast
    };
})();
