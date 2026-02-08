package com.dudu.deductionengine.api;

import com.dudu.deductionengine.core.engine.DeductionEngine;
import com.dudu.deductionengine.core.model.DeductRequest;
import com.dudu.deductionengine.core.model.DeductResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RestController
@RequestMapping("/deduct")
public class DeductController {

    @Resource
    private DeductionEngine deductionEngine;

    @PostMapping
    public DeductResult deduct(@RequestBody DeductRequest request) {
        return deductionEngine.deduct(request);
    }
}
