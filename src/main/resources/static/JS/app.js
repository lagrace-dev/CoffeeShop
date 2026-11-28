document.addEventListener("DOMContentLoaded", () => {
    const loadingEl = document.getElementById('loading');
    const userListEl = document.getElementById('user-list');
    const userForm = document.getElementById('user-form');
    const formTitle = document.getElementById('form-title');
    const submitBtn = document.getElementById('submit-btn');
    const cancelBtn = document.getElementById('cancel-btn');
    const userSelfLinkInput = document.getElementById('user-self-link');

    let editingUrl = null; // Variable pour savoir si on est en mode édition

    // 1. Charger les utilisateurs (GET avec Axios)
    async function loadUsers() {
        userListEl.innerHTML = '';
        loadingEl.style.display = 'block';

        try {
            const response = await axios.get('/api/users');
            loadingEl.style.display = 'none';

            // Axios met directement les données dans response.data
            const data = response.data;
            const users = data._embedded ? data._embedded.userList : [];

            if (users.length === 0) {
                userListEl.innerHTML = '<li>Aucun utilisateur trouvé.</li>';
                return;
            }

            users.forEach(user => {
                const li = document.createElement('li');
                
                li.innerHTML = `
                    <div class="user-info">
                        <span><strong>Nom :</strong> ${user.username}</span>
                        <span><strong>Rôle :</strong> ${user.role}</span>
                        <a href="${user._links.self.href}" target="_blank" style="font-size: 0.8rem;">🔗 Lien HATEOAS</a>
                    </div>
                    <div class="user-actions">
                        <button class="btn-edit">✏️ Modifier</button>
                        <button class="btn-delete">🗑️ Supprimer</button>
                    </div>
                `;

                // Bouton Supprimer (DELETE via HATEOAS + Axios)
                li.querySelector('.btn-delete').addEventListener('click', async () => {
                    try {
                        await axios.delete(user._links.self.href);
                        li.remove();
                    } catch (error) {
                        const backendMessage = error.response?.data?.message || "Erreur lors de la suppression";
                        alert("Impossible de supprimer : " + backendMessage);
                    }
                });

                // Bouton Modifier (Remplir le formulaire pour le PUT)
                li.querySelector('.btn-edit').addEventListener('click', () => {
                    document.getElementById('username').value = user.username;
                    document.getElementById('password').value = ''; // Par sécurité, on vide le mdp
                    userSelfLinkInput.value = user._links.self.href; // On stocke l'URL HATEOAS
                    
                    formTitle.textContent = "Modifier l'utilisateur";
                    submitBtn.textContent = "Mettre à jour";
                    cancelBtn.style.display = 'inline-block';
                    editingUrl = user._links.self.href;
                });

                userListEl.appendChild(li);
            });

        } catch (error) {
            console.error(error);
            const backendMessage = error.response?.data?.message || "Erreur de connexion à l'API.";
            loadingEl.innerHTML = `<span style="color: red;">${backendMessage}</span>`;
        }
    }

    // 2. Gérer la soumission (POST pour création ou PUT pour modification avec Axios)
    userForm.addEventListener('submit', async (e) => {
        e.preventDefault();

        const userData = {
            username: document.getElementById('username').value,
            password: document.getElementById('password').value,
            role: "USER"
        };

        try {
            if (editingUrl) {
                // Mode PUT (Mise à jour via l'URL HATEOAS)
                await axios.put(editingUrl, userData);
            } else {
                // Mode POST (Création)
                await axios.post('/api/users', userData);
            }

            resetForm();
            loadUsers(); // Recharge la liste proprement

        } catch (error) {
            // C'est ici que tu récupères l'erreur personnalisée de ton @RestControllerAdvice Java !
            const backendMessage = error.response?.data?.message || "Erreur lors de l'enregistrement";
            console.error(error);
            alert("Erreur : " + backendMessage);
        }
    });

    // 3. Bouton Annuler l'édition
    cancelBtn.addEventListener('click', resetForm);

    function resetForm() {
        userForm.reset();
        formTitle.textContent = "Ajouter un utilisateur";
        submitBtn.textContent = "Ajouter l'utilisateur";
        cancelBtn.style.display = 'none';
        editingUrl = null;
        userSelfLinkInput.value = '';
    }

    // Charger les utilisateurs au démarrage de la page
    loadUsers();
});