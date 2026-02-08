package com.dudu.deductionengine.core.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DeductResult {

    private boolean success;

    private String message;

    public static DeductResult ok() {
        return new DeductResult(true, "SUCCESS");
    }

    public static DeductResult fail(String msg) {
        return new DeductResult(false, msg);
    }
}
