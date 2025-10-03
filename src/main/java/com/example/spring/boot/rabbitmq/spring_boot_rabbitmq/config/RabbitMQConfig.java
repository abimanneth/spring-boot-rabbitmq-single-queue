package com.example.spring.boot.rabbitmq.spring_boot_rabbitmq.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import static com.example.spring.boot.rabbitmq.spring_boot_rabbitmq.constants.RabbitMQConstants.*;

@Configuration
public class RabbitMQConfig {


    @Bean
    public Queue helloQueue() {
        return new Queue(QUEUE_NAME,false);
    }

    @Bean
    public TopicExchange helloExchange() {
        return new TopicExchange(EXCHANGE_NAME);
    }

    @Bean
    public Binding helloBinding(Queue helloQueue, TopicExchange helloExchange) {
        return BindingBuilder.bind(helloQueue).to(helloExchange).with(ROUTING_KEY);
    }
}
