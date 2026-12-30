
const chatBox = document.getElementById("chatBox");
const userInput = document.getElementById("userInput");
const sendBtn = document.getElementById("sendBtn");

function addMessage(message, sender) {
    const messageDiv = document.createElement("div");

    messageDiv.classList.add("message");
    messageDiv.classList.add(
        sender === "user" ? "user-message" : "bot-message"
    );

    messageDiv.textContent = message;
    chatBox.appendChild(messageDiv);

    chatBox.scrollTop = chatBox.scrollHeight;
}

async function sendMessage(event) {
    event.preventDefault();

    const message = userInput.value.trim();

    if (message === "") {
        return;
    }

    addMessage(message, "user");

    userInput.value = "";
    sendBtn.disabled = true;

    try {
        const response = await fetch("/api/chat", {
            method: "POST",
            headers: {
                "Content-Type": "text/plain"
            },
            body: message
        });

        if (!response.ok) {
            throw new Error("Server error");
        }

        const botReply = await response.text();

        addMessage(botReply, "bot");

    } catch (error) {
        addMessage(
            "Sorry! Unable to connect to the chatbot. Please try again.",
            "bot"
        );

        console.error(error);

    } finally {
        sendBtn.disabled = false;
        userInput.focus();
    }
}

function sendSuggestion(message) {
    userInput.value = message;
    document.querySelector(".input-area").requestSubmit();
}
function clearChat() {
    const chatBox = document.getElementById("chatBox");

    chatBox.innerHTML = `
        <div class="message bot-message">
            Hello! 👋 Welcome to IntelliBot.
            How can I help you today?
        </div>
    `;
}