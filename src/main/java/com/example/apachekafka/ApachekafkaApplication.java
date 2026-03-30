package com.example.apachekafka;

import com.example.apachekafka.service.ConsoleProducer;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ApachekafkaApplication {

    public static void main(String[] args) {
        SpringApplication.run(ApachekafkaApplication.class, args);
    }

    @Bean
    public CommandLineRunner runner(ConsoleProducer consoleProducer) {
        return args -> {
            new Thread(consoleProducer).start();
        };
    }
}