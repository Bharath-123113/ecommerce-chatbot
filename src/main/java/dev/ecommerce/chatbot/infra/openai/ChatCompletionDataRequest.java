package dev.ecommerce.chatbot.infra.openai;

public record ChatCompletionDataRequest(String systemMessage, String userMessage) {
}
