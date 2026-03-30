package com.example.apachekafka.service;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class ConsoleProducer implements Runnable {

    private final KafkaTemplate<String, String> kafkaTemplate;

    public ConsoleProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    public void run() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("Type reply: ");
            String msg = scanner.nextLine();

            kafkaTemplate.send("response-topic", msg);
        }
    }
}