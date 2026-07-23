package com.retailer.rewards.calculator.service;

import com.retailer.rewards.calculator.dto.RewardPointReportDTO;

import java.time.LocalDate;
import java.util.List;

public interface RewardService {
    List<RewardPointReportDTO> getAllCustomerRewardPoints();
    RewardPointReportDTO getRewardPointsByCustomerId(Long customerId);
    List<RewardPointReportDTO> getRewardPointsByTransactionDateRange(LocalDate start, LocalDate end);
    RewardPointReportDTO getRewardPointsByCustomerIdAndTransactionDateRange(Long customerId, LocalDate start, LocalDate end);
}
