# Sprint 4, Module 11 Java Development (Adolfo)

## Overview

This assignment focused on installing and running Ollama locally, downloading a lightweight language model, and connecting to it from a Java application using the Ollama REST API.

The project was developed using Java 17, Maven, and Jackson for JSON serialization/deserialization. The application sends prompts to a locally running Ollama instance and retrieves responses from the selected model.

The assignment covered:

- Installing and configuring Ollama
- Downloading and testing a local language model
- Creating a Java client using `HttpClient`
- Sending prompts through the Ollama API
- Receiving and parsing model responses
- Maintaining conversation history (memory)
- Using system prompts to modify model behavior
- Comparing responses generated under different personas

---

# Project Requirements

## Software Requirements

- Java 17+
- Maven 3.8+
- Ollama installed and running
- Downloaded model:
  - `qwen2.5:3b`

## Verify Installation

Check Java version:

```bash
java -version
```

Check Ollama version:

```bash
ollama --version
```

Verify Ollama service:

```bash
curl http://localhost:11434/api/tags
```

---

# Running the Application

From the root of the Maven project:

```bash
mvn clean compile
```

Execute the application:

```bash
mvn exec:java -Dexec.mainClass="com.tec.ollama.Main"
```

---

# Evidence

## Screenshot 1 – Ollama Running

Shows the Ollama service running locally.

![Screenshot 1](evidence/ss1.png)

---

## Screenshot 2 – Model Running in Terminal

Shows a successful interaction with the downloaded model using:

```bash
ollama run qwen2.5:3b
```

![Screenshot 2](evidence/ss2.png)

---

## Screenshot 3 – Java Application Response

Shows the Java application successfully sending a prompt through the Ollama API and receiving a response from the model.

![Screenshot 3](evidence/ss3.png)

---

## Screenshot 4 – Conversation Memory Working

This screenshot demonstrates conversation memory across multiple turns.

For this test, Ollama was called directly from the terminal rather than through a Java script. The conversation included at least three turns where the model successfully remembered information provided in previous messages and used that context when answering follow-up questions.

![Screenshot 4](evidence/ss4.png)

---

## Screenshot 5 – Different System Prompts

This screenshot demonstrates the effect of different system prompts on model behavior.

For this test, Ollama was called directly from the terminal rather than through a Java script. The same question was asked twice while changing the system prompt, resulting in noticeably different responses and personalities.

![Screenshot 5](evidence/ss5.png)

---

# Questions

## 6. What model did you use? How much RAM does it use?

### Model Used

```
qwen2.5:3b
```

### RAM Usage

Replace the value below with the amount observed in Activity Monitor while the model was loaded:

```
Approximately 0.2 GB of RAM
```

---

## 7. What happens if you send a follow-up message without the conversation history?

When a follow-up message is sent without including previous conversation history, the model loses all context from earlier interactions.

For example:

User:

```text
My name is Yael.
```

Follow-up request sent without history:

```text
What is my name?
```

Result:

The model is unable to answer correctly because the original message is not included in the request payload.

This demonstrates that Large Language Models do not inherently remember previous interactions. Context is maintained only when prior messages are included in the request.

---

## 8. Try the same question with temperature: 0.0 and temperature: 0.9. What changes?

### Question Used

Replace with the question you tested:

```text
The difference was noticeable but not dramatic. With temperature 0.9 the response included slightly more varied wording and additional details, while temperature 0.0 produced a more direct and consistent answer. Since the tested question was highly factual, the impact of temperature was limited.
```

### Temperature = 0.0

Response characteristics:

- More deterministic
- More consistent between runs
- Less creative
- More focused on factual or direct answers

### Temperature = 0.9

Response characteristics:

- More creative
- More varied wording
- Greater diversity in phrasing
- Increased likelihood of generating alternative explanations or examples

# Authors

| Name | Student ID |
|--------|--------|
| José Emilio Inzunza García | A01644973 |
| Yael García Morelos | A01352461 |
| Patricio Blanco Rafols | A01642057 |
| Arturo Gómez Gómez | A07106692 |
| Andrés Gallego López | A01645740 |
