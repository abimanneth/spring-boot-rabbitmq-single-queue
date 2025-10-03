package com.example.spring.boot.rabbitmq.spring_boot_rabbitmq.producer;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import static com.example.spring.boot.rabbitmq.spring_boot_rabbitmq.constants.RabbitMQConstants.EXCHANGE_NAME;
import static com.example.spring.boot.rabbitmq.spring_boot_rabbitmq.constants.RabbitMQConstants.ROUTING_KEY;

@Service
public class MessageProducer {
    private final RabbitTemplate rabbitTemplate;

    public MessageProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void send(String message) {
        System.out.println("Sending message: " + message);
        rabbitTemplate.convertAndSend(EXCHANGE_NAME, ROUTING_KEY, message);
    }
}
