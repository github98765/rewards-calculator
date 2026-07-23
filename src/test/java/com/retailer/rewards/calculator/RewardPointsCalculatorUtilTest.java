package com.retailer.rewards.calculator;

import com.retailer.rewards.calculator.util.RewardPointsCalculatorUtil;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RewardPointsCalculatorUtilTest {

    @Test
    @DisplayName("Should return 0 when amount is null")
    void shouldReturnZeroWhenAmountIsNull() {

        int points = RewardPointsCalculatorUtil.calculateRewardPoints(null);

        assertEquals(0, points);
    }

    @Test
    @DisplayName("Should return 0 when amount is less than or equal to 50")
    void shouldReturnZeroWhenAmountIsLessThanOrEqualTo50() {

        assertEquals(0,
                RewardPointsCalculatorUtil.calculateRewardPoints(BigDecimal.valueOf(30)));

        assertEquals(0,
                RewardPointsCalculatorUtil.calculateRewardPoints(BigDecimal.valueOf(50)));
    }

    @Test
    @DisplayName("Should calculate points correctly between 51 and 100")
    void shouldCalculatePointsBetween51And100() {

        assertEquals(25,
                RewardPointsCalculatorUtil.calculateRewardPoints(BigDecimal.valueOf(75)));

        assertEquals(50,
                RewardPointsCalculatorUtil.calculateRewardPoints(BigDecimal.valueOf(100)));
    }

    @Test
    @DisplayName("Should calculate points correctly when amount is greater than 100")
    void shouldCalculatePointsAbove100() {

        assertEquals(90,
                RewardPointsCalculatorUtil.calculateRewardPoints(BigDecimal.valueOf(120)));

        assertEquals(150,
                RewardPointsCalculatorUtil.calculateRewardPoints(BigDecimal.valueOf(150)));

        assertEquals(250,
                RewardPointsCalculatorUtil.calculateRewardPoints(BigDecimal.valueOf(200)));
    }
}