package com.att.ms_demo_consumer.kafka;

import com.att.ms_demo_consumer.dto.ChangeStatusRequest;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaConsumer {
    private final ObjectMapper objectMapper = new ObjectMapper();

    @KafkaListener(
            topics = "${spring.kafka.topic.change-status}",
            groupId = "${spring.kafka.consumer.group-id}"
    )
    public void consume(ConsumerRecord<String, String> record) {
        try {
            String message = record.value();
            ChangeStatusRequest request = objectMapper.readValue(message, ChangeStatusRequest.class);

            var context = request.getChangeStatusRequestEBM().getContext();
            var config = request.getChangeStatusRequestEBM().getConfiguration();

            System.out.printf("Mensaje recibido de Kafka:%n - orderId=%s%n - MSISDN=%s%n - status=%s%n",
                    context.getOrderId(), config.getCurrentMSISDN(), context.getStatus());

        } catch (Exception e) {
            System.err.println("Error al deserializar mensaje: " + e.getMessage());
        }
    }
}
