# Interactive Study Tool – Economics (Oligopoly)

An AI-powered interactive study tool inspired by NotebookLM, built as part of an internship assignment. The tool enables students to ask questions and receive context-aware text and audio answers strictly based on a provided Economics PDF and YouTube video.

## 🖥️ Frontend Preview

![Interactive Study Tool UI](screenshots/demo.jpeg)


## 🚀 Features

- 📄 PDF-based learning (Oligopoly chapter – AQA)
- 📺 YouTube video integration (concept explanations)
- 💬 Interactive Q&A (NotebookLM-style)
- 🔒 Context-restricted answers (no external knowledge)
- 🔊 Automatic audio responses (Text-to-Speech)
- 🎤 Voice input support (Speech-to-Text)
- ❌ Rejects unrelated questions clearly

## 🛠️ Tech Stack

### Frontend
- HTML, CSS, JavaScript
- Web Speech API (TTS + STT)

### Backend
- Java
- Spring Boot
- REST APIs

### AI
- OpenAI Chat Completions API
- Prompt-based context control

## 📁 Project Structure
```
Assignment/
├── backend/
│   ├── src/main/java/com/studytool/
│   ├── pom.xml
│   └── application.properties
│
├── frontend/
│   ├── index.html
│   ├── style.css
│   ├── script.js
│   └── assets/
│       └── oligopoly-chapter-AQA.pdf
│
└── README.md
```

## ▶️ How to Run

### Backend
```
cd backend
mvn spring-boot:run
```
Runs on: http://localhost:8080

### Frontend
```
cd frontend
python -m http.server 5500
```
Open: http://localhost:5500

⚠️ Do not open index.html using file://

## 🧪 Sample Questions

- What is an oligopoly?
- Why are prices rigid in oligopoly markets?
- What is the kinked demand curve?
- Why is non-price competition important in oligopoly?

Unrelated questions are rejected automatically.

## 🎥 Demo Video

A short demo video showcasing the complete working of the Interactive Study Tool, including:
- PDF access
- Context-aware question answering
- Audio responses
- Voice input
- YouTube video integration

🔗 **Watch Demo Video:** [Click here to view](https://drive.google.com/file/d/1oY8IVddzhFagnDXuVsB4QYD5SfAcqPfg/view?usp=sharing)


## ✅ Assignment Requirements Status

| Requirement | Status |
|-------------|--------|
| PDF input | ✅ |
| YouTube input | ✅ |
| Interactive Q&A | ✅ |
| Audio dialogue | ✅ |
| NotebookLM-style behavior | ✅ |
| Working code | ✅ |
| Demo link | ✅ |

## 👤 Author

Gunje Sundar Kumar
Computer Science & Engineering Student
