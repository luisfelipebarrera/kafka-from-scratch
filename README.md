
# Kafka from Scratch

Architecture

```
com.felipebarrera.kafkafromscratch.chat
├── domain
│   ├── model
│   │   ├── PromptRequest.java          <-- Pure models
│   │   └── GeneratedToken.java
│   └── port
│       ├── in                          <-- INPUT PORTS (Interfaces)
│       │   ├── SendPromptUseCase.java      (It calls the RestController)
│       │   └── ProcessPromptUseCase.java   (He calls it Kafka’s Consumer)
│       └── out                         <-- OUTPUT PORTS (Interfaces)
│           ├── ChatEventPublisherPort.java (Implemented by Kafka)
│           └── LlmStreamingPort.java       (It is implemented by Ollama/Spring AI)
├── application
│   └── service                         <-- USE CASE IMPLEMENTATION
│       ├── SendPromptService.java
│       └── ProcessPromptService.java
└── infrastructure
    ├── adapter
    │   ├── in                          <-- INPUT ADAPTERS
    │   │   ├── web/ChatRestController.java
    │   │   └── event/KafkaPromptConsumer.java
    │   └── out                         <-- OUTPUT ADAPTERS
    │       ├── event/KafkaChatEventPublisherAdapter.java
    │       └── ai/OllamaStreamingAdapter.java
    └── config
        └── ChatBeanConfig.java         <-- Register application @Beans
```