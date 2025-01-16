function deleteComment(ticketId,commentId) {
    const context = document.querySelector('base').getAttribute('href');
    const url = context + "tickets/"+ticketId+"/comment/"+commentId;
    const options = {method : "DELETE"};

    fetch(url, options).then(r => {
            if(r.ok){
                const repliesContainer = document.getElementById("replies_"+commentId);
                repliesContainer.remove();
                const commentContainer = document.getElementById("parent_"+commentId);
                commentContainer.remove();
            }
        }
    )
}
