package com.example.chat_gateway_service.controller;

import com.example.chat_gateway_service.model.UserMessageEvent;
import com.example.chat_gateway_service.producer.UserMessageProducer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
@Slf4j
public class ChatWebSocketController {

    private final UserMessageProducer producer;

    @MessageMapping("/send")
    @SendTo("/topic/messages")
    public UserMessageEvent send(@Payload UserMessageEvent event) {

        log.info("📨 WebSocket message received: {}", event);

        // 🔥 THIS calls Kafka
        producer.publish(event);

        // 🔁 Echo back to connected clients
        return event;
    }
}
