# Ecommerce-chatbot

An intelligent chatbot application for customer service and product recommendations, built with Java and the Spring Boot framework.

## Features

- Real-time chat interface
- OpenAI integration for natural language processing
- Markdown support for formatted responses
- Responsive design
- Token Counting Utility
- Maven Build System
- Synchronous & Asynchronous Chat

## Tech Stack

- Backend:
  - Java 17
  - Spring Boot
  - Spring Webflux
  - Thymeleaf

- Frontend:
  - HTML5
  - CSS3
  - JavaScript
  - jQuery
  - Marked.js for Markdown rendering

- AI Integration:
  - OpenAI API
  - Simple OpenAI Java client
  - JTokkit for token counting

## Prerequisites

- Java 17+
- Maven
- OpenAI API key
- OpenAI Assistant ID

## Configuration
Create an application.properties file in src/main/resources/.

Add your OpenAI API key and Assistant ID to this file.

Configure API Credentials:
Create a file named `application.properties` in the `src/main/resources/` directory and add your OpenAI API key and Assistant ID:

app.openai.api.key=YOUR_OPENAI_API_KEY
app.openai.assistant.id=YOUR_OPENAI_ASSISTANT_ID


This is the main configuration step required to get the application running.

### Recomended way

1. Install maven dependencies:

```shell
mvn clean install
```

2. Run Spring Boot

```shell
mvn spring-boot:run
```

3. Then access localhost:8080

### Alternative form

1. Build the project

```shell
mvn clean package -f pom.xml
```

2. Navigate to maven target folder

```shell
cd target
```

3. Run the application replacing with your variables

```shell
java "-Dspring.profiles.active=prod" "-DOPENAI_API_KEY=your_api_key_here" "-DOPENAI_ASSISTANT_ID=your_assistant_id_here" -jar chatbot-0.0.1-SNAPSHOT.jar
```

4. Then access localhost:8080

## Project Structure

```structure
src/
└── main/
    ├── java/
    │   └── dev/ecommerce/chatbot/
    │       ├── web/
    │       │   ├── controller/
    │       │   └── dto/
    │       ├── domain/
    │       │   └── service/
    │       ├── infra/
    │       │   └── openai/
    │       └── ChatbotApplication.java
    └── resources/
        ├── static/
        │   ├── css/
        │   └── js/
        ├── templates/
```

## Dependencies
spring-boot-starter-thymeleaf: Starter for using Thymeleaf, a modern server-side Java template engine.

spring-boot-starter-web: Starter for building web applications with Spring MVC.

spring-boot-starter-webflux: Starter for building reactive web applications using Spring WebFlux.

simple-openai: A simple client library for interacting with the OpenAI API.

jtokkit: A tokenizer library for counting tokens.

spring-boot-devtools: Provides fast application restarts and LiveReload for development. (Runtime scope)

spring-boot-starter-test: Starter for testing Spring Boot applications with libraries like JUnit and Mockito. (Test scope)

reactor-test: Provides testing utilities for Project Reactor. (Test scope)
