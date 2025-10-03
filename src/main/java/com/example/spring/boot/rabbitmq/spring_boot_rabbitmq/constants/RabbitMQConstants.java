package com.example.spring.boot.rabbitmq.spring_boot_rabbitmq.constants;

public class RabbitMQConstants {
    public static final String EXCHANGE_NAME = "hello_exchange";
    public static final String ROUTING_KEY = "hello_routing_key";
    public static final String QUEUE_NAME = "hello_queue";
    private RabbitMQConstants() {
        throw new AssertionError("Cannot be instantiated");
    }
}
