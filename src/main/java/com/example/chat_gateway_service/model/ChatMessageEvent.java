package com.example.chat_gateway_service.model;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChatMessageEvent {
    private String conversationId;
    private String userId;
    private String message;
}
