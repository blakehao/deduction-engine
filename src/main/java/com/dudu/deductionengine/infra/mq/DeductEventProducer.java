package com.dudu.deductionengine.infra.mq;

import com.dudu.deductionengine.core.model.DeductEvent;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component
public class DeductEventProducer {

    @Resource
    private RabbitTemplate rabbitTemplate;

    public void send(DeductEvent event) {
        rabbitTemplate.convertAndSend(
                RabbitConfig.DEDUCT_EXCHANGE,
                "deduct",
                event
        );
    }
}
