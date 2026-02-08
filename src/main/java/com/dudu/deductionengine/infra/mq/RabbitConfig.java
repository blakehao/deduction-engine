package com.dudu.deductionengine.infra.mq;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    public static final String DEDUCT_EXCHANGE = "deduct.exchange";
    public static final String DEDUCT_QUEUE = "deduct.queue";

    @Bean
    public DirectExchange deductExchange() {
        return new DirectExchange(DEDUCT_EXCHANGE);
    }

    @Bean
    public Queue deductQueue() {
        return new Queue(DEDUCT_QUEUE, true);
    }

    @Bean
    public Binding binding() {
        return BindingBuilder
                .bind(deductQueue())
                .to(deductExchange())
                .with("deduct");
    }
}
