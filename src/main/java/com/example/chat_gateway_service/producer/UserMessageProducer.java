package com.example.chat_gateway_service.producer;

import com.example.chat_gateway_service.model.UserMessageEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class UserMessageProducer {

    private final KafkaTemplate<String, UserMessageEvent> kafkaTemplate;

    public UserMessageProducer(KafkaTemplate<String, UserMessageEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publish(UserMessageEvent event) {
        try {
            kafkaTemplate
                    .send("user-messages", event.getConversationId(), event)
                    .get();

            log.info("✅ Message published to Kafka | conversationId={}",
                    event.getConversationId());

        } catch (Exception e) {
            log.error("❌ Kafka publish failed", e);
            throw new RuntimeException("Kafka publish failed", e);
        }
    }
}


