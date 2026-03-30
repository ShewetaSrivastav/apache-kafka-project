package com.example.apachekafka.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumer {
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ResponseConsumer responseConsumer;

    public KafkaConsumer(KafkaTemplate<String, String> kafkaTemplate,
                         ResponseConsumer responseConsumer) {
        this.kafkaTemplate = kafkaTemplate;
        this.responseConsumer = responseConsumer;
    }

    @KafkaListener(topics = "test-topic", groupId = "my-group")
    public void consume(String message) {
        System.out.println("Received: " + message);

        String reply = "Hi " + message;

    }
}

