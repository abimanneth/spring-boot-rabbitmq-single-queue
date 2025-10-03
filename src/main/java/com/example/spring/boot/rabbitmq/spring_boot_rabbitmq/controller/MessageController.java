package com.example.spring.boot.rabbitmq.spring_boot_rabbitmq.controller;

import com.example.spring.boot.rabbitmq.spring_boot_rabbitmq.producer.MessageProducer;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/messages")
public class MessageController {

    private final MessageProducer producer;

    public MessageController(MessageProducer producer) {
        this.producer = producer;
    }

    @PostMapping("/send")
    public String sendMessage(@RequestParam String text) {
        producer.send(text);
        return "Message sent: " + text;
    }
}