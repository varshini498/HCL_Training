package com.hcl.designpatterns.strategy;

public class ScholarshipFeeStrategy implements FeeStrategy {

    @Override
    public double calculateFee(double baseFee) {

        return baseFee * 0.80;
    }
}