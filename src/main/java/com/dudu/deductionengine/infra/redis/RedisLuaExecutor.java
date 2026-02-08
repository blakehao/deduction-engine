package com.dudu.deductionengine.infra.redis;

import org.springframework.core.io.ClassPathResource;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Arrays;

@Component
public class RedisLuaExecutor {

    @Resource
    private StringRedisTemplate stringRedisTemplate;

    private static final DefaultRedisScript<Long> DEDUCT_SCRIPT;

    static {
        DEDUCT_SCRIPT = new DefaultRedisScript<>();
        DEDUCT_SCRIPT.setLocation(new ClassPathResource("lua/deduct.lua"));
        DEDUCT_SCRIPT.setResultType(Long.class);
    }

    public Long executeDeduct(String resourceKey, String requestId, Long amount) {
        return stringRedisTemplate.execute(
                DEDUCT_SCRIPT,
                Arrays.asList(resourceKey, buildIdempotentKey(requestId)),
                amount.toString()
        );
    }

    private String buildIdempotentKey(String requestId) {
        return "deduct:request:" + requestId;
    }
}
