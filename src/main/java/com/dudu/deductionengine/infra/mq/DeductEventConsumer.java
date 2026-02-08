package com.dudu.deductionengine.infra.mq;

import com.dudu.deductionengine.core.model.DeductEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class DeductEventConsumer {

    @RabbitListener(queues = RabbitConfig.DEDUCT_QUEUE)
    public void consume(DeductEvent event) {
        // 1️⃣ 幂等校验（DB or Redis）
        // 2️⃣ 写入数据库
        // 3️⃣ 记录处理日志
        log.info("Consume deduct event: {}", event);
    }
}
