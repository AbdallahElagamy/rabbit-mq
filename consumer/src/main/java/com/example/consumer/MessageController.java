package com.example.consumer;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/messages")
@CrossOrigin(origins = "*")
public class MessageController {
    private final MessageListener listener;

    public MessageController(MessageListener listener) {
        this.listener = listener;
    }

    @GetMapping
    public List<String> getMessages() {
        return listener.getMessages();
    }
}

