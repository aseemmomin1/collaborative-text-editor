package com.example.controller;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class SocketController {
    
    @MessageMapping("/edit")
    @SendTo("/topic/document")
    public String editDocument(String message) {
        return message; // Broadcast the message to everyone subscribed
    }
}
