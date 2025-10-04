package com.example.microserviceThree;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {
    @KafkaListener(topics = "demo-topic", groupId = "ms3-group")
    public void consume(String message) {
        System.out.println("MS3 Consumed directly: " + message);
    }
}

