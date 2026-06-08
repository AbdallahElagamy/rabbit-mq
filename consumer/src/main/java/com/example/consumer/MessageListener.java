package com.example.consumer;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Component
public class MessageListener {
    private final List<String> messages = new CopyOnWriteArrayList<>();

    @RabbitListener(queues = RabbitConfig.QUEUE)
    public void receive(String payload) {
        messages.add(payload);
        System.out.println("Received: " + payload);
    }

    public List<String> getMessages() {
        return messages;
    }
}

