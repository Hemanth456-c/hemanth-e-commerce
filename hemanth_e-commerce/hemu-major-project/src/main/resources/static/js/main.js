/**
 * Global UI: mobile nav, add-to-cart buttons on listing page.
 */
document.addEventListener('DOMContentLoaded', () => {
    Cart.updateBadge();

    const navToggle = document.getElementById('navToggle');
    const mainNav = document.getElementById('mainNav');
    if (navToggle && mainNav) {
        navToggle.addEventListener('click', () => {
            mainNav.classList.toggle('open');
        });
    }

    document.querySelectorAll('.add-to-cart-btn').forEach((btn) => {
        if (btn.id === 'detailAddBtn') return;
        btn.addEventListener('click', () => {
            Cart.addItem({
                id: btn.dataset.id,
                name: btn.dataset.name,
                price: parseFloat(btn.dataset.price),
                image: btn.dataset.image
            });
            Cart.showToast('Added to cart');
        });
    });

    const categoryFilter = document.getElementById('categoryFilter');
    const searchForm = document.getElementById('searchForm');
    if (categoryFilter && searchForm) {
        categoryFilter.addEventListener('change', () => searchForm.submit());
    }
});
