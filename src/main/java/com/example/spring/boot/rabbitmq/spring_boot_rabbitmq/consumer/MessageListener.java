package com.example.spring.boot.rabbitmq.spring_boot_rabbitmq.consumer;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import static com.example.spring.boot.rabbitmq.spring_boot_rabbitmq.constants.RabbitMQConstants.QUEUE_NAME;

@Component
public class MessageListener {

    @RabbitListener(queues = QUEUE_NAME)
    public void receiveMessage(String message) {
        System.out.println("Received message: " + message);
    }
}