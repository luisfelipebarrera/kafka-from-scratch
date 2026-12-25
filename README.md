
# Kafka from Scratch 


## Running project

Infrastructure
```bash
docker compose up -d
docker compose down
docker compose down -v # remove volumes
```

Backend
```bash
mvn spring-boot:run
```

Frontend
```bash
npm install
ng serve
```


## Application Summary and Objective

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


## Architecture

Backend:

/kafka-from-scratch/backend/com/felipebarrera/kafkafromscratch
├── KafkaFromScratchApplication.java
├── chat
│   ├── application
│   │   ├── dto
│   │   ├── mapper
│   │   ├── port
│   │   │   ├── in
│   │   │   │   ├── ProcessPromptUseCase.java
│   │   │   │   └── SendPromptUseCase.java
│   │   │   └── out
│   │   │       ├── ChatEventPublisherPort.java
│   │   │       ├── ChatHistoryPort.java
│   │   │       ├── LlmModelCatalogPort.java
│   │   │       └── LlmStreamingPort.java
│   │   └── service
│   │       └── ProcessPromptService.java
│   ├── domain
│   │   └── model
│   │       ├── AiModel.java
│   │       ├── GeneratedToken.java
│   │       └── PromptRequest.java
│   └── infrastructure
│       └── adapter
│           ├── in
│           │   ├── event
│           │   │   └── KafkaPromptConsumer.java
│           │   └── web
│           │       ├── ChatRestController.java
│           │       └── ModelRestController.java
│           └── out
│               └── ai
│                   ├── OllamaModelCatalogAdapter.java
│                   └── OllamaStreamingApapter.java
├── common
│   ├── application
│   ├── domain
│   └── infrastructure
│       ├── adapter
│       │   ├── dto
│       │   │   ├── ApiResponse.java
│       │   │   ├── Metadata.java
│       │   │   └── Pagination.java
│       │   └── web
│       │       ├── CorsFilterConfig.java
│       │       └── GlobalExceptionHandler.java
│       ├── config
│       │   ├── ApplicationConfig.java
│       │   ├── KafkaConsumerConfig.java
│       │   ├── KafkaProperties.java
│       │   └── kafkaProducerConfig.java
│       └── event
│           ├── consumer
│           └── producer
│               └── KafkaProducer.java
└── user
    ├── application
    │   ├── port
    │   │   ├── in
    │   │   │   ├── GetUserByEmailUseCase.java
    │   │   │   └── UserResult.java
    │   │   └── out
    │   │       └── UserRepositoryPort.java
    │   └── service
    │       └── GetUSerByEmailService.java
    ├── domain
    │   └── model
    │       └── User.java
    └── infrastructure
        ├── adapter
        │   ├── in
        │   │   ├── kafka
        │   │   └── web
        │   │       ├── UserController.java
        │   │       ├── dto
        │   │       │   ├── UserRequest.java
        │   │       │   └── UserResponse.java
        │   │       └── mapper
        │   │           └── UserMapper.java
        │   └── out
        │       ├── kafka
        │       │   ├── dto
        │       │   └── mapper
        │       └── persistence
        │           ├── document
        │           │   └── UserDocument.java
        │           ├── mongo
        │           │   └── UserMongoAdapter.java
        │           └── repository
        │               └── UserRepository.java
        ├── config
        │   └── UserBeanConfig.java
        └── event
            └── UserKafkaEventConsumer.java


Frontend:

/kafka-from-scratch/frontend
├── src
│   ├── app
│   │   ├── app.config.ts
│   │   ├── app.css
│   │   ├── app.html
│   │   ├── app.routes.ts
│   │   ├── app.spec.ts
│   │   ├── app.ts
│   │   ├── core
│   │   │   ├── guards
│   │   │   │   ├── session-guard.spec.ts
│   │   │   │   └── session-guard.ts
│   │   │   ├── models
│   │   │   │   ├── ai-model.model.ts
│   │   │   │   ├── api-response.model.ts
│   │   │   │   ├── chat.model.ts
│   │   │   │   ├── index.ts
│   │   │   │   └── user.model.ts
│   │   │   └── services
│   │   │       ├── ai-api.spec.ts
│   │   │       ├── ai-api.ts
│   │   │       ├── session.store.spec.ts
│   │   │       ├── session.store.ts
│   │   │       └── sse.service.ts
│   │   └── features
│   │       ├── chat
│   │       │   ├── chat-workspace
│   │       │   │   ├── chat-workspace.css
│   │       │   │   ├── chat-workspace.html
│   │       │   │   ├── chat-workspace.spec.ts
│   │       │   │   └── chat-workspace.ts
│   │       │   ├── chat.component.css
│   │       │   ├── chat.component.html
│   │       │   └── chat.component.ts
│   │       └── onboarding
│   │           ├── onboarding.component.css
│   │           ├── onboarding.component.html
│   │           ├── onboarding.component.ts
│   │           ├── onboarding.css
│   │           ├── onboarding.html
│   │           ├── onboarding.spec.ts
│   │           └── onboarding.ts
│   ├── index.html
│   ├── main.ts
│   └── styles.css
├── tsconfig.app.json
├── tsconfig.json
└── tsconfig.spec.json

