package org.example.hackathon_de06.controller;

import lombok.RequiredArgsConstructor;
import org.example.hackathon_de06.service.ChatService;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/chat")
@RequiredArgsConstructor
public class ChatController {
    // Ví dụ
    // @PostMapping
    // public String chat() {
    //
    // return chatClient.prompt()
    // .user()
    // .advisors(a -> a.param("chat_memory_conversation_id", ))
    // .advisors(QuestionAnswerAdvisor.builder(vectorStore).build())
    // .call()
    // .content();
    // }
    private final ChatService ChatService;

    public ChatController(ChatService chatService) {
        this.ChatService = chatService;
    }
    @PostMapping("/chat")
    public String chat(@RequestBody String userMessage) {
        return ChatService.chat(userMessage);
    }
}
