
# Kafka from Scratch

Architecture

## Backend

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
    │   │   ├── web/UserRestController.java
    │   │   └── event/KafkaPromptConsumer.java
    │   └── out                         <-- OUTPUT ADAPTERS
    │       ├── event/KafkaChatEventPublisherAdapter.java
    │       └── ai/OllamaStreamingAdapter.java
    └── config
        └── ChatBeanConfig.java         <-- Register application @Beans
```

## Frontend

```   
frontend                                            # Angular v22 Project 
└── src/                     
    ├── environments/
    ├── environment.ts                              # apiUrl: 'http://localhost:8080/api'
    │   └── environment.prod.ts
    ├── app/
    │   ├── core/                                   # Singleton services, models & interceptors
    │   │   ├── models/
    │   │   │   ├── user.model.ts                   # Interfaces UserProfile, AiModel
    │   │   │   └── chat.model.ts                   # Interfaces ChatSession, ChatMessage
    │   │   ├── services/
    │   │   │   ├── session.store.ts                # Global states with Signals + localStorage
    │   │   │   └── ai-api.service.ts               # HTTP y Streaming (SSE/Fetch) calls
    │   │   └── guards/
    │   │       └── session.guard.ts                # Redirect to /onboarding without user
    │   │
    │   ├── features/                               # Views and business components
    │   │   ├── onboarding/
    │   │   │   └── onboarding.component.ts         # Progressive form by mail
    │   │   └── chat/
    │   │       ├── chat-workspace.component.ts     # Main chat container
    │   │       └── components/
    │   │           ├── chat-sidebar.component.ts   # Chat history (MongoDB)
    │   │           ├── chat-messages.component.ts  # Bubbles and Markdown rendering
    │   │           └── chat-input.component.ts     # Input + on-the-fly model selector
    │   │
    │   ├── app.component.ts       
    │   ├── app.config.ts         # provideRouter, provideHttpClient(withFetch())
    │   └── app.routes.ts         # Routes: /onboarding y /chat
    │
    ├── index.html
    ├── main.ts
    └── styles.css
```


Application Summary and Objective

• Summary: A conversational AI-powered web chat application (using Ollama/local LLMs), built using a Hexagonal Architecture (Ports & Adapters) with an end-to-end reactive, event-driven approach.
• Technical Objective (POC): To demonstrate how to decouple heavy LLM processing using Apache Kafka, maintain non-blocking communication via Spring WebFlux and Reactive MongoDB, and consume responses in real-time (token streaming) through a modern Angular interface utilizing Signals and Server-Sent Events (SSE).
• Functional Objective: To allow users to quickly identify themselves via email (eliminating password friction), select their preferred AI model, submit prompts, and retain their conversation history.

Definition of System Use Cases

To maintain a clean architecture, we divide the use cases into two contexts (User/Onboarding and Chat):

Module A: User Management

1. UC-01: Retrieve User by Email (GetUserByEmailUseCase)
• Actor: User (via the initial onboarding form). 
• Flow: The user enters their email. The system searches MongoDB. If the user exists, their profile and default model are returned; if not, a 404 Not Found status is returned, prompting the frontend to display the remaining registration fields.
2. UC-02: Register / Update User (RegisterUserUseCase)
• Flow: If the email was not found in UC-01, the user provides their name and selects a default AI model (e.g., llama3, mistral). This information is saved to MongoDB, and the user proceeds to the chat. 

Module B: Conversations and AI (Chat)

3. UC-03: List Chat History by User (GetUserChatsUseCase)
• Flow: Once the user is identified, the left sidebar queries MongoDB for previous chat sessions associated with that user.
4. UC-04: Send Prompt (SendPromptUseCase)
• Flow: The user writes a message within a session (new or existing). The backend validates the input, persists the user's message, publishes an event to Kafka (`chat-prompts`), and immediately returns a `202 Accepted` response.
5. UC-05: Process Prompt and Stream Tokens (ProcessPromptUseCase)
• Flow: A Kafka consumer reads the prompt, invokes Ollama in streaming mode, saves the complete response once finished, and streams each token in real-time to the frontend via SSE (Server-Sent Events).

Technical Clarification:

The implementation must be reactive, returning a `Mono<User>`.
In Spring WebFlux, when using a reactive MongoDB driver (`ReactiveMongoRepository`), we must not call `.block()` to force synchronous execution (doing so would block Netty’s Event Loop threads and trigger runtime exceptions). The entire flow—from MongoDB through the Use Case to the Controller—will be handled within a `Mono<T>` rather than on a synchronous thread.
