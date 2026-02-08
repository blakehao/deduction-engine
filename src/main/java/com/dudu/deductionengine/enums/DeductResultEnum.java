package com.dudu.deductionengine.enums;

public enum DeductResultEnum {
    SUCCESS(1L, "扣减成功"),
    RESOURCE_NOT_ENOUGH(0L, "资源不足"),
    DUPLICATE_REQUEST(2L, "重复请求"),
    ;

    private Long code;
    private String desc;

    DeductResultEnum(Long code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public Long getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }
}
