package com.hcl.fee;

public class FeeCalculator {

    private static final double BASE_FEE = 50000.0;

    public double calculateFee(int marks) {

        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException(
                "Marks must be between 0 and 100"
            );
        }

        double discount;

        if (marks >= 90) {
            discount = 0.30;
        } else if (marks >= 75) {
            discount = 0.20;
        } else if (marks >= 60) {
            discount = 0.10;
        } else {
            discount = 0.0;
        }

        return BASE_FEE - (BASE_FEE * discount);
    }
}