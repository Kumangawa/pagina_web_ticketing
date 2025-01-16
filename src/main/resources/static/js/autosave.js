
function saveTitle(title){
    const ticketIdElement = document.getElementById("ticketId");

    const context = document.querySelector('base').getAttribute('href');
    const url = context + "tickets/"+ticketIdElement.value+"/updateField";
    const options = {
        method : "PATCH",
        body: JSON.stringify({
            fieldName: "title",
            value: title
        }),
        headers: {
            'Content-type': 'application/json; charset=UTF-8',
        },
    };

    fetch(url, options).then(r => {
            if(r.ok) {
                const titleInput = document.getElementById("title")
                titleInput.style.border = "5px solid green";
                setTimeout(function () {
                    titleInput.style.border = "";
                }, 3000);
            }
        }
    ).catch(error => {
        console.log(error)
        const titleInput = document.getElementById("title")
        titleInput.style.border = "5px solid red";
        setTimeout(function () {
            titleInput.style.border = "";
        }, 3000);
    })
}

function saveDescription(description){
    const ticketIdElement = document.getElementById("ticketId");

    const context = document.querySelector('base').getAttribute('href');
    const url = context + "tickets/"+ticketIdElement.value+"/updateField";
    const options = {
        method : "PATCH",
        body: JSON.stringify({
            fieldName: "description",
            value: description
        }),
        headers: {
            'Content-type': 'application/json; charset=UTF-8',
        },
    };

    fetch(url, options).then(r => {
            if(r.ok) {
                const descriptionInput = document.getElementById("description")
                descriptionInput.style.border = "5px solid green";
                setTimeout(function () {
                    descriptionInput.style.border = "";
                }, 3000);
            }
        }
    ).catch(error =>{
        console.log(error);
        const descriptionInput = document.getElementById("description")
        descriptionInput.style.border = "5px solid red";
        setTimeout(function () {
            descriptionInput.style.border = "";
        }, 3000);
    })
}
