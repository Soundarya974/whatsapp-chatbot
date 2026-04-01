package com.example.whatsappchatbot.controller;

import com.example.whatsappchatbot.model.IncomingMessage;
import com.example.whatsappchatbot.model.OutgoingMessage;
import com.example.whatsappchatbot.service.ChatService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/webhook")
public class WebhookController {

    private static final Logger logger = LoggerFactory.getLogger(WebhookController.class);
    private final ChatService chatService;

    public WebhookController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping
    public ResponseEntity<OutgoingMessage> receiveMessage(@RequestBody IncomingMessage incoming) {
        logger.info("Received message from [{}]: {}", incoming.getFrom(), incoming.getMessage());

        String reply = chatService.getReply(incoming.getMessage());
        OutgoingMessage response = new OutgoingMessage(incoming.getFrom(), reply);

        logger.info("Sending reply to [{}]: {}", incoming.getFrom(), reply);
        return ResponseEntity.ok(response);
    }
}