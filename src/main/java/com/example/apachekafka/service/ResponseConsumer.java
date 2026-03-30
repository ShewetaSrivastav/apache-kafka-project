package com.example.apachekafka.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class ResponseConsumer {

    private String latestMessage = "";

    @KafkaListener(topics = "response-topic", groupId = "my-group")
    public void listen(String message) {
        System.out.println("Response: " + message);

        // 👇 yahi missing tha
        setLatestMessage(message);
    }

    public synchronized void setLatestMessage(String message) {
        this.latestMessage = message;
    }

    public synchronized String getLatestMessage() {
        return latestMessage;
    }
}