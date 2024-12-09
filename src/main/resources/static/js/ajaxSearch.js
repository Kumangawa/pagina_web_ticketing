const searchInput = document.querySelector("#searchInput"); // Assicurati che l'ID sia corretto
const contentContainer = document.querySelector("#content_container"); // Seleziona il container da aggiornare

searchInput.addEventListener("keyup", function () {
    const query = searchInput.value.trim();

    if (query.length > 2 || query.length === 0) {
        search(query);
    }
});

function search(query) {
    const context = document.querySelector("base")?.getAttribute("href") || "/";
    const url = `${context}ticket/search?q=${encodeURIComponent(query)}`;

    fetch(url, { method: "GET" })
        .then(response => {
            if (!response.ok) {
                throw new Error("Errore nella richiesta: " + response.status);
            }
            return response.json();
        })
        .then(tickets => {
            updateContent(tickets, query);
        })
        .catch(error => {
            console.error("Errore durante la ricerca:", error);
        });
}

function updateContent(tickets, query) {
    let articles = '';

    tickets.forEach(ticket => {
        const date = new Date(ticket.date);
        const dateFormatted = `${date.getHours()}:${date.getMinutes()} ${date.getDate()}/${date.getMonth() + 1}/${date.getFullYear()}`;

        articles += `
            <article class="col-sm-6 col-md-4">
                <div class="card mb-4 shadow-sm">
                    <div class="card-body">
                        <p style="color:grey">
                            <span>#${ticket.id}</span>
                            <span class="badge bg-primary detail-status">${ticket.status}</span>
                            <strong>${ticket.type}</strong> | <span>${dateFormatted}</span> by <a href="#">${ticket.author}</a>
                        </p>
                        <strong><span class="card-title">${ticket.title}</span></strong>
                        <hr>
                        <p class="card-description"><span>${ticket.description}</span></p>
                        <div class="d-flex justify-content-between align-items-center">
                            <div class="btn-group">
                                <a class="btn btn-sm btn-outline-secondary" href="ticket/${ticket.id}">View</a>
                            </div>
                        </div>
                    </div>
                </div>
            </article>
        `;
    });

    if (tickets.length === 0) {
        articles = '<article class="col-md-4"><p>Nessun ticket trovato</p></article>';
    }

    contentContainer.innerHTML = `
        <h2 class="mt-4">Risultati ricerca: ${query} 
            <a class="btn btn-sm btn-danger" href="/">Chiudi</a>
        </h2>
        <section class="row">${articles}</section>
    `;
}
