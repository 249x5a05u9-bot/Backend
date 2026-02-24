package com.example.chatapp.entity;

import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class Message {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private  User sender;

    @ManyToOne
    private  User receiver;

    private String content;
    private LocalDateTime timestamp;
}

