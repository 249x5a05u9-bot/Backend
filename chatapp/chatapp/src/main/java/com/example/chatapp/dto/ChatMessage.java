package com.example.chatapp.dto;

import lombok.Data;

@Data
public class ChatMessage {

    private String content;
    private String receiverUsername;
}
