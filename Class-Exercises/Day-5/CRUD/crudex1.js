window.onload = function(){
    loadUsers();
}

function updatePosts(event){
    event.preventDefault();
    const apiUrl = "https://jsonplaceholder.typicode.com/posts/";
    var id = document.getElementById("user-id").value;
    var userid = document.getElementById("title").value;
    var body = document.getElementsById("body").value;

    var jsonObject = {
        url:apiUrl,
        method:"PUT",
        data:JSON.stringify
    }
}