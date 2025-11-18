# DeepSeek Chat Example with LangChain4j & Vert.x

This is a simple Java project demonstrating how to use **DeepSeek** with **LangChain4j** to generate AI responses. The project uses `OpenAiChatModel` to send prompts and receive responses.

---

## 📦 Requirements

- Java 17+  
- Maven  
- DeepSeek API key  

---


```bash
export DEEPSEEK_API_KEY="your_deepseek_api_key"
```

```bash
curl -X POST http://localhost:8080/ask \
     -H "Content-Type: text/plain" \
     -d "Give me a fun fact about coffee."
```
