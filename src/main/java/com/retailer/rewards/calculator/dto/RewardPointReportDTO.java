package com.retailer.rewards.calculator.dto;

import lombok.*;

import java.util.Map;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RewardPointReportDTO {
    private Long customerId;
    private String customerName;
    private String mobileNumber;
    private Map<String, Integer> monthlyPoints;
    private Integer totalPoints;
}
