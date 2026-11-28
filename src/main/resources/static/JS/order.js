document.addEventListener("DOMContentLoaded", () => {
    const productIdInput = document.getElementById("cart-product-id");
    const quantityInput = document.getElementById("cart-quantity");
    const addToCartBtn = document.getElementById("add-to-cart-btn");
    const refreshCartBtn = document.getElementById("refresh-cart-btn");
    const cartEmptyMsg = document.getElementById("cart-empty-msg");
    const cartItemsList = document.getElementById("cart-items-list");
    const cartFooter = document.getElementById("cart-footer");
    const cartTotalEl = document.getElementById("cart-total");
    const checkoutUserIdInput = document.getElementById("checkout-user-id");
    const checkoutBtn = document.getElementById("checkout-btn");
    const feedbackEl = document.getElementById("cart-feedback");

    function showFeedback(message, isError = false) {
        if (!feedbackEl) return;
        feedbackEl.innerHTML = `<span style="color: ${isError ? 'red' : 'green'};">${message}</span>`;
    }

    function getAxiosErrorMessage(error, fallback) {
        const data = error.response?.data;
        if (!data) return fallback;
        if (typeof data === "string") return data;
        return data.message || data.error || fallback;
    }

    // 1. Charger et afficher le panier courant (GET /api/cart)
    async function loadCart() {
        try {
            const response = await axios.get("/api/cart");
            renderCart(response.data);
        } catch (error) {
            console.error(error);
            showFeedback(getAxiosErrorMessage(error, "Erreur lors du chargement du panier."), true);
        }
    }

    // 2. Afficher les articles et le total
    function renderCart(cart) {
        const items = cart?.items || [];
        cartItemsList.innerHTML = "";

        if (items.length === 0) {
            cartEmptyMsg.style.display = "block";
            cartFooter.style.display = "none";
            cartTotalEl.textContent = "0.0";
            return;
        }

        cartEmptyMsg.style.display = "none";
        cartFooter.style.display = "block";

        items.forEach(item => {
            const product = item.product || {};
            const itemTotal = item.totalPrice ?? ((product.price || 0) * (item.quantity || 0));

            const li = document.createElement("li");
            li.innerHTML = `
                <div>
                    <strong>${product.name ?? "Produit #" + product.id}</strong>
                    — Quantité : <strong>${item.quantity}</strong>
                    — Prix unitaire : ${product.price ?? "-"}
                    — Sous-total : <strong>${itemTotal}</strong>
                </div>
                <button type="button" class="btn-delete" data-product-id="${product.id}">🗑️ Retirer</button>
            `;

            li.querySelector(".btn-delete").addEventListener("click", async () => {
                try {
                    const res = await axios.delete(`/api/cart/remove/${product.id}`);
                    renderCart(res.data);
                    showFeedback("Article retiré du panier.");
                } catch (error) {
                    console.error(error);
                    showFeedback(getAxiosErrorMessage(error, "Impossible de retirer l'article."), true);
                }
            });

            cartItemsList.appendChild(li);
        });

        cartTotalEl.textContent = cart.totalAmount ?? "0.0";
    }

    // 3. Ajouter au panier (POST /api/cart/add?productId=...&quantity=...)
    addToCartBtn?.addEventListener("click", async () => {
        const productId = parseInt(productIdInput.value, 10);
        const quantity = parseInt(quantityInput.value, 10) || 1;

        if (!productId || productId < 1) {
            showFeedback("Veuillez saisir un ID produit valide.", true);
            return;
        }

        try {
            const response = await axios.post("/api/cart/add", null, {
                params: { productId, quantity }
            });
            renderCart(response.data);
            showFeedback("Produit ajouté au panier.");
        } catch (error) {
            console.error(error);
            showFeedback(getAxiosErrorMessage(error, "Erreur lors de l'ajout au panier."), true);
        }
    });

    // 4. Valider la commande (POST /api/orders?userId=...)
    checkoutBtn?.addEventListener("click", async () => {
        const userId = parseInt(checkoutUserIdInput.value, 10);

        if (!userId || userId < 1) {
            showFeedback("Veuillez saisir un ID utilisateur valide.", true);
            return;
        }

        try {
            const response = await axios.post("/api/orders", null, {
                params: { userId }
            });
            const createdOrder = response.data;
            await loadCart(); // Vide l'affichage du panier après checkout
            showFeedback(`Commande #${createdOrder.id} créée avec succès (statut : ${createdOrder.status}).`);
        } catch (error) {
            console.error(error);
            showFeedback(getAxiosErrorMessage(error, "Erreur lors de la création de la commande."), true);
        }
    });

    refreshCartBtn?.addEventListener("click", loadCart);

    // Chargement initial du panier
    loadCart();
});