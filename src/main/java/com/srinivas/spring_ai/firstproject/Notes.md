# Spring AI Multi-Model Integration Notes

## Overview

Spring AI supports integrating multiple AI models (Groq, Mistral, Gemini, OpenAI, Claude, etc.) in a single application.

There are two common approaches for implementing multi-model support.

---

## Approach 1: Separate ChatClient Beans

### Configuration

Create one ChatClient bean for each model.

```java
@Bean
public ChatClient groqClient(OpenAiChatModel groqModel) {
    return ChatClient.builder(groqModel).build();
}

@Bean
public ChatClient mistralClient(MistralAiChatModel mistralModel) {
    return ChatClient.builder(mistralModel).build();
}
```

### Usage

```java
@Autowired
@Qualifier("groqClient")
private ChatClient groqClient;

@Autowired
@Qualifier("mistralClient")
private ChatClient mistralClient;
```

### Advantages

* Easy to understand
* Simple implementation
* Suitable for beginners
* Good when working with only 2-3 models

### Disadvantages

* More bean definitions
* More qualifiers
* Becomes difficult to manage as the number of models increases
* Not ideal for large-scale applications

### Recommended Use Cases

* Learning Spring AI
* Small projects
* Portfolio projects
* Applications with a limited number of models

---

## Approach 2: Inject Models and Create ChatClient Dynamically

### Configuration

Inject the models directly.

```java
@Autowired
private OpenAiChatModel groqModel;

@Autowired
private MistralAiChatModel mistralModel;
```

### Dynamic ChatClient Creation

```java
public String ask(ChatModel model, String prompt) {

    return ChatClient.builder(model)
            .build()
            .prompt(prompt)
            .call()
            .content();
}
```

### Usage

```java
ask(groqModel, "Hello");
ask(mistralModel, "Hello");
```

### Advantages

* Cleaner architecture
* Fewer bean definitions
* Easy to add new models
* Better scalability
* More maintainable
* Suitable for enterprise applications

### Disadvantages

* Slightly more complex initially
* Requires runtime model selection logic

### Recommended Use Cases

* Production applications
* Enterprise projects
* Applications supporting multiple LLM providers
* Systems with dynamic model selection

---

The dynamic approach is generally considered the preferred architecture because it scales better as the number of supported AI models grows.
