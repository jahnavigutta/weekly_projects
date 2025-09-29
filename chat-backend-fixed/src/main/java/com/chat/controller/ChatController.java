package com.chat.controller;

import com.chat.model.ChatMessage;
import com.chat.service.KafkaMessageService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/chat")
public class ChatController {

    private final KafkaMessageService kafkaMessageService;

    public ChatController(KafkaMessageService kafkaMessageService) {
        this.kafkaMessageService = kafkaMessageService;
    }

    @PostMapping("/send")
    public String sendMessage(@RequestBody ChatMessage message) {
        kafkaMessageService.sendMessage("chat-topic", message);
        return "Message sent from " + message.getFrom() + ": " + message.getText();
    }
}


