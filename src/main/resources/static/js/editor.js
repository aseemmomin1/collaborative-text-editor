const editor = document.getElementById("editor");
const socket = new SockJS('/ws');
const stompClient = Stomp.over(socket);

stompClient.connect({}, function (frame) {
    console.log('Connected: ' + frame);
    stompClient.subscribe('/topic/document', function (response) {
        if (editor.value !== response.body) {
            editor.value = response.body; // Update text area content
        }
    });
});

editor.addEventListener('input', function() {
