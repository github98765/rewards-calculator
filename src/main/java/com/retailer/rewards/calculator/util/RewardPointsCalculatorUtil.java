package com.retailer.rewards.calculator.util;

import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;

@Slf4j
public final class RewardPointsCalculatorUtil {

    private RewardPointsCalculatorUtil(){

    }

    public static int calculateRewardPoints(BigDecimal amount){
        if( amount == null || amount.compareTo(BigDecimal.valueOf(50)) <= 0){
            return 0;
        }

        if(amount.compareTo(BigDecimal.valueOf(100)) <= 0){
            return amount.subtract(BigDecimal.valueOf(50)).intValue();
        }

        return 50 + amount.subtract(BigDecimal.valueOf(100)).multiply(BigDecimal.valueOf(2)).intValue();
    }
}
