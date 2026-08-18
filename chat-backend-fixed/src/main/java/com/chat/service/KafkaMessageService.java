package com.chat.service;

import com.chat.model.ChatMessage;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaMessageService {

    private final KafkaTemplate<String, ChatMessage> kafkaTemplate;

    public KafkaMessageService(KafkaTemplate<String, ChatMessage> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMessage(String topic, ChatMessage message) {
    if (topic != null && message != null) {
        kafkaTemplate.send(topic, message);
    }
}
}




