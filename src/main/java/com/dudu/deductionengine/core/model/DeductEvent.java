package com.dudu.deductionengine.core.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DeductEvent {

    private String bizType;

    private String bizId;

    private String resourceKey;

    private Long amount;

    private String requestId;

    private Long eventTime;
}
