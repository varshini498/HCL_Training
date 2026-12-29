package com.hcl.designpatterns.strategy;

public class RegularFeeStrategy implements FeeStrategy {

    @Override
    public double calculateFee(double baseFee) {

        return baseFee;
    }
}