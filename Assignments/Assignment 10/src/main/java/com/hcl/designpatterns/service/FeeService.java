package com.hcl.designpatterns.service;

import com.hcl.designpatterns.strategy.FeeStrategy;

public class FeeService {

    private final FeeStrategy strategy;

    public FeeService(FeeStrategy strategy) {

        this.strategy = strategy;
    }

    public double calculateFee(double baseFee) {

        return strategy.calculateFee(baseFee);
    }
}