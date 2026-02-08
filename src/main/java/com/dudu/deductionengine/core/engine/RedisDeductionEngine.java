package com.dudu.deductionengine.core.engine;

import com.dudu.deductionengine.core.model.DeductEvent;
import com.dudu.deductionengine.core.model.DeductRequest;
import com.dudu.deductionengine.core.model.DeductResult;
import com.dudu.deductionengine.enums.DeductResultEnum;
import com.dudu.deductionengine.infra.mq.DeductEventProducer;
import com.dudu.deductionengine.infra.redis.RedisLuaExecutor;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Objects;

@Component
public class RedisDeductionEngine implements DeductionEngine {

    @Resource
    private RedisLuaExecutor redisLuaExecutor;

    @Resource
    private DeductEventProducer eventProducer;

    @Override
    public DeductResult deduct(DeductRequest request) {

        String resourceKey = buildResourceKey(request);

        Long result = redisLuaExecutor.executeDeduct(
                resourceKey,
                request.getRequestId(),
                request.getAmount()
        );

        if (Objects.equals(result, DeductResultEnum.SUCCESS.getCode())) {
            DeductEvent event = new DeductEvent(
                    request.getBizType(),
                    request.getBizId(),
                    request.getResourceKey(),
                    request.getAmount(),
                    request.getRequestId(),
                    System.currentTimeMillis()
            );
            eventProducer.send(event);
            return DeductResult.ok();
        }
        if (Objects.equals(result, DeductResultEnum.DUPLICATE_REQUEST.getCode())) {
            return DeductResult.fail("DUPLICATE_REQUEST");
        }
        return DeductResult.fail("RESOURCE_NOT_ENOUGH");
    }

    private String buildResourceKey(DeductRequest request) {
        return "resource:" + request.getBizType() + ":" + request.getResourceKey();
    }
}
