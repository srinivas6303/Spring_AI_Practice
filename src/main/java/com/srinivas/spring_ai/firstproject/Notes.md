## Prompt and Chat Response

- Worked with metadata in Spring AI.
- Created and used `Prompt` objects.
- Passed a list of messages to a `Prompt`.
- Used both `UserMessage` (user prompt) and `SystemMessage` (system prompt).
- Sent prompts to the AI model and received responses.
- Extracted the generated output using:

```java
chatResponse.getResult().getOutput()
```

- Explored the structure of `ChatResponse`, `Result`, and `Output` objects.