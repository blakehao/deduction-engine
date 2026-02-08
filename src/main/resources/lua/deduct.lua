-- KEYS[1]: resource key
-- KEYS[2]: idempotent key
-- ARGV[1]: deduct amount

-- 幂等校验
if redis.call('exists', KEYS[2]) == 1 then
    return 2
end

local current = tonumber(redis.call('get', KEYS[1]) or "0")
local deduct = tonumber(ARGV[1])

if current < deduct then
    return 0
end

-- 扣减
redis.call('decrby', KEYS[1], deduct)

-- 写入幂等标记（可设置 TTL）
redis.call('set', KEYS[2], 1, 'EX', 3600)

return 1
