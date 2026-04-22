package com.example.chatbot.controller;

import com.example.chatbot.dto.MessageRequest;
import com.example.chatbot.dto.MessageResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WebhookController {

    private static final Logger logger = LoggerFactory.getLogger(WebhookController.class);

    @PostMapping("/webhook")
    public MessageResponse handleWebhook(@RequestBody MessageRequest request) {
        logger.info("Received new message: {}", request.getMessage());

        String incomingText = request.getMessage() != null ? request.getMessage().trim() : "";
        String replyText;

        if (incomingText.equalsIgnoreCase("Hi")) {
            replyText = "Hello";
        } else if (incomingText.equalsIgnoreCase("Bye")) {
            replyText = "Goodbye";
        } else {
            replyText = "I only understand 'Hi' and 'Bye' at the moment.";
        }

        logger.info("Replying with: {}", replyText);
        return new MessageResponse(replyText);
    }
}
