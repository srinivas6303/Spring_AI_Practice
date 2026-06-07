# Spring AI - defaultOptions()

## What is defaultOptions()?

`defaultOptions()` is used to define default AI model settings for a specific `ChatClient`.

These settings are automatically applied to every request made through that client unless overridden at the request level.

## Example

```java
@Bean("MistralClient")
public ChatClient mistralClient(MistralAiChatModel mistralAiChatModel) {

    return ChatClient.builder(mistralAiChatModel)
            .defaultOptions(
                    MistralAiChatOptions.builder()
                            .temperature(0.7)
                            .maxTokens(200)
                            .build()
            )
            .build();
}
```

---

# Places Where AI Options Can Be Configured

Spring AI allows configuring model options in multiple locations.

## 1. application.properties

```properties
spring.ai.mistralai.chat.options.temperature=0.7
spring.ai.mistralai.chat.options.max-tokens=200
```

### Advantages

- Centralized configuration
- Easy to modify without changing code
- Suitable for application-wide defaults

### Disadvantages

- Same configuration applies to all requests
- Less flexibility

### When to Use

- Most requests require the same settings
- Defining global defaults

---

## 2. ChatClient defaultOptions()

```java
@Bean
public ChatClient chatClient(ChatModel chatModel) {

    return ChatClient.builder(chatModel)
            .defaultOptions(
                    MistralAiChatOptions.builder()
                            .temperature(0.7)
                            .maxTokens(200)
                            .build()
            )
            .build();
}
```

### Advantages

- Client-specific configuration
- Avoids repeating options in every request
- Multiple ChatClients can have different behaviors

### Disadvantages

- Less flexible than request-level customization

### When to Use

- Creating specialized ChatClients
- Different clients need different AI behavior

Example:

```java
@Bean("creativeClient")
public ChatClient creativeClient() {
    ...
}

@Bean("codingClient")
public ChatClient codingClient() {
    ...
}
```

---

## 3. Request-Level Options

```java
String response = chatClient.prompt()
        .user("Write a creative story")
        .options(
                MistralAiChatOptions.builder()
                        .temperature(1.0)
                        .maxTokens(500)
                        .build()
        )
        .call()
        .content();
```

### Advantages

- Maximum flexibility
- Custom settings for individual requests

### Disadvantages

- Repetitive code
- Harder to maintain

### When to Use

- A specific request requires different settings
- Temporarily overriding defaults

---

## 4. Model Bean Configuration

```java
@Bean
public MistralAiChatModel mistralModel() {
    return new MistralAiChatModel(...);
}
```

### Advantages

- Shared configuration across all clients using the model

### Disadvantages

- Difficult to customize for individual clients

### When to Use

- All ChatClients should share the same configuration

---

# Configuration Priority

When the same option is configured in multiple places, Spring AI follows this priority order:

```text
Request Options (Highest Priority)
        ↓
defaultOptions()
        ↓
application.properties
        ↓
Model Defaults (Lowest Priority)
```

## Example

### application.properties

```properties
spring.ai.mistralai.chat.options.temperature=0.3
```

### defaultOptions()

```java
.defaultOptions(
        MistralAiChatOptions.builder()
                .temperature(0.7)
                .build()
)
```

### Request-Level Option

```java
.options(
        MistralAiChatOptions.builder()
                .temperature(1.0)
                .build()
)
```

### Final Value Used

```text
temperature = 1.0
```

Because request-level options have the highest priority.

---

# Best Practices

### Use application.properties

- For global defaults
- For environment-specific configuration

### Use defaultOptions()

- For client-specific defaults
- When creating multiple ChatClients with different purposes

### Use Request-Level Options

- For one-time customizations
- When a specific request needs special behavior

### Use Model Bean Configuration

- For shared model-level settings
- When all clients should behave similarly

---

# Recommended Approach

```text
Global Defaults
    ↓
application.properties

Client-Specific Defaults
    ↓
defaultOptions()

Request-Specific Overrides
    ↓
prompt().options()
```

This approach keeps configuration clean, maintainable, and flexible.