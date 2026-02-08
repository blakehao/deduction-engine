package com.dudu.deductionengine.core.engine;

import com.dudu.deductionengine.core.model.DeductRequest;
import com.dudu.deductionengine.core.model.DeductResult;

public interface DeductionEngine {

    /**
     * 执行资源扣减
     */
    DeductResult deduct(DeductRequest request);
}
