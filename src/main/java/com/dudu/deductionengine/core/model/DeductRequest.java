package com.dudu.deductionengine.core.model;

import lombok.Data;

@Data
public class DeductRequest {

    /**
     * 业务类型：POINT / STOCK / COUPON
     */
    private String bizType;

    /**
     * 业务唯一标识（如订单号）
     */
    private String bizId;

    /**
     * 扣减资源的 Key（如 stock:skuId）
     */
    private String resourceKey;

    /**
     * 扣减数量
     */
    private Long amount;

    /**
     * 请求唯一幂等号
     */
    private String requestId;
}
