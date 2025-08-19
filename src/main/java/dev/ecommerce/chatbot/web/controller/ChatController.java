package dev.ecommerce.chatbot.web.controller;

import dev.ecommerce.chatbot.domain.service.ChatbotService;
import dev.ecommerce.chatbot.web.dto.ChatResponse;
import dev.ecommerce.chatbot.web.dto.QuestionDto;
import io.github.sashirestela.openai.common.content.ContentPart;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.CompletableFuture;

@Controller
@RequestMapping({"/", "chat"})
public class ChatController {

    private static final String CHAT_PAGE = "chat";
    private final ChatbotService service;

    public ChatController(ChatbotService service) {
        this.service = service;
    }

    @GetMapping("clear")
    public String clearConversation() {
        service.clearHistory();
        return "redirect:/chat";
    }

    @GetMapping
    public String loadChatbotPage(Model model) {
        return CHAT_PAGE;
    }

    @PostMapping
    @ResponseBody
    public String answerQuestion(@RequestBody QuestionDto dto) {
        ContentPart response = service.getResponse(dto.question());
        var answer = new ChatResponse(response);
        return answer.getText();
    }
    @PostMapping("/async")
    @ResponseBody
    public CompletableFuture<String> answerQuestionAsync(@RequestBody QuestionDto dto) {
        return service.getResponseAsync(dto.question())
                .thenApply(response -> new ChatResponse(response).getText());
    }
}
