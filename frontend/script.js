const chat = document.getElementById("chat");
const questionInput = document.getElementById("question");
const pdfViewer = document.getElementById("pdfViewer");

let recognition;
let isListening = false;

function addMessage(text, type = "bot") {
  const bubble = document.createElement("div");
  bubble.className = "chat-bubble";

  const icon = document.createElement("div");
  icon.className = "bot-icon";
  icon.innerText = type === "user" ? "U" : "T";

  const content = document.createElement("div");
  content.className = "text-content";
  content.innerText = text;

  bubble.appendChild(icon);
  bubble.appendChild(content);
  chat.appendChild(bubble);
  chat.scrollTop = chat.scrollHeight;
}

function autoExpand(el) {
  el.style.height = "auto";
  el.style.height = el.scrollHeight + "px";
}

function openPDF() {
  pdfViewer.style.display = "block";
  chat.style.display = "none";
}

function speak(text) {
  speechSynthesis.cancel();
  const u = new SpeechSynthesisUtterance(text);
  u.lang = "en-US";
  u.rate = 0.95;
  speechSynthesis.speak(u);
}

function ask() {
  const question = questionInput.value.trim();
  if (!question) return;

  addMessage(question, "user");
  questionInput.value = "";
  autoExpand(questionInput);

  fetch("http://localhost:8080/ask-question", {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ question })
  })
    .then(res => res.json())
    .then(data => {
      addMessage(data.answer, "bot");
      speak(data.answer);
    })
    .catch(() => {
      addMessage("Backend not reachable", "bot");
    });
}

questionInput.addEventListener("keydown", e => {
  if (e.key === "Enter" && !e.shiftKey) {
    e.preventDefault();
    ask();
  }
});

function toggleMic(btn) {
  if (!("webkitSpeechRecognition" in window)) {
    alert("Speech recognition not supported");
    return;
  }

  if (!recognition) {
    recognition = new webkitSpeechRecognition();
    recognition.lang = "en-US";

    recognition.onresult = e => {
      questionInput.value = e.results[0][0].transcript;
      autoExpand(questionInput);
    };

    recognition.onend = () => {
      isListening = false;
      btn.classList.remove("listening");
    };
  }

  if (!isListening) {
    recognition.start();
    isListening = true;
    btn.classList.add("listening");
  } else {
    recognition.stop();
  }
}
