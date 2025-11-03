package com.att.ms_demo_consumer.kafka;

import com.att.ms_demo_consumer.dto.ChangeStatusRequestEBMDto;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaConsumer {
    @KafkaListener(topics = "att-topic6", groupId = "att-group1")
    public void consumeMessage(ChangeStatusRequestEBMDto message) {
        System.out.println("Received message: " + message);
    }
}
