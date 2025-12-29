package com.example.chat_gateway_service.controller;

import com.example.chat_gateway_service.model.UserMessageEvent;
import com.example.chat_gateway_service.producer.UserMessageProducer;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final UserMessageProducer producer;

    public ChatController(UserMessageProducer producer) {
        this.producer = producer;
    }

    @PostMapping("/send")
    public ResponseEntity<String> sendMessage(
            @Valid @RequestBody UserMessageEvent event) {

        event.setTimestamp(Instant.now());
        producer.publish(event);

        return ResponseEntity.ok("Message published to Kafka");
    }
}

