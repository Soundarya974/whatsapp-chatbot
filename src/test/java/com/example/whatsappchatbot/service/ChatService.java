package com.example.whatsappchatbot.service;

import org.springframework.stereotype.Service;

@Service
public class ChatService {

    public String getReply(String message) {
        if (message == null) return "Please send a message.";

        return switch (message.trim()) {
            case "Hi" -> "Hello!";
            case "Bye" -> "Goodbye!";
            default -> "Sorry, I didn't understand that. Try saying Hi or Bye.";
        };
    }
}