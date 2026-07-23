package com.retailer.rewards.calculator.controller;

import com.retailer.rewards.calculator.dto.RewardPointReportDTO;
import com.retailer.rewards.calculator.service.RewardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/rewards")
@RequiredArgsConstructor
@Slf4j
@Tag(   name = "Customer Reward Points Calculator API",
        description = "APIs for calculating customer reward points"
)
public class RewardPointController {

    private final RewardService rewardService;

    @Operation(
            summary = "Get reward points report for all customers",
            description = "Returns monthly and total reward points for all customers"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Reward Points retrieved successfully"
                    ),
                    @ApiResponse(
                            responseCode = "500",
                            description = "Internal Server Error"
                    )
            }
    )
    @GetMapping
    public ResponseEntity<List<RewardPointReportDTO>> getAllCustomerRewardPointsReport(){
        log.info("START :: calling getAllCustomerRewardPointsReport()");
        List<RewardPointReportDTO> response = rewardService.getAllCustomerRewardPoints();
        log.info("END :: getAllCustomerRewardPointsReport()");
        return ResponseEntity.ok(response);
    }

    @Operation(
            summary = "Get reward points report by customer ID",
            description = "Returns monthly and total reward points for a customer"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Reward Points retrieved successfully"
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Customer not found"
                    ),
                    @ApiResponse(
                            responseCode = "500",
                            description = "Internal Server Error"
                    )
            }
    )
    @GetMapping("/{customerId}")
    public ResponseEntity<RewardPointReportDTO> getRewardPointsReportByCustomerId(
            @PathVariable Long customerId) {
        log.info("START :: calling getRewardPointsReportByCustomerId(), customerId={}",customerId);
        RewardPointReportDTO response = rewardService.getRewardPointsByCustomerId(customerId);
        log.info("END :: getRewardPointsReportByCustomerId(), customerId={}",customerId);
        return ResponseEntity.ok(response);
    }

    @Operation(
            summary = "Get reward points report for customers by date range",
            description = "Returns monthly and total reward points calculated between given dates"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Reward Points retrieved successfully"
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "Invalid date range or request parameter"
                    ),
                    @ApiResponse(
                            responseCode = "500",
                            description = "Internal Server Error"
                    )
            }
    )
    @GetMapping("/date-range")
    public ResponseEntity<List<RewardPointReportDTO>> getRewardPointsReportByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        log.info("START :: calling getRewardPointsReportByDateRange(), startDate={}, endDate={}",startDate, endDate);
        List<RewardPointReportDTO> response = rewardService.getRewardPointsByTransactionDateRange(startDate, endDate);
        log.info("END :: getRewardPointsReportByDateRange(), startDate={}, endDate={}",startDate, endDate);
        return ResponseEntity.ok(response);
    }

    @Operation(
            summary = "Get reward points report for a customer by customer Id and date range",
            description = "Returns monthly and total reward points calculated based on the customer Id and date range"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Reward Points retrieved successfully"
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "Invalid date range or request parameter"
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Customer not found"
                    ),
                    @ApiResponse(
                            responseCode = "500",
                            description = "Internal Server Error"
                    )
            }
    )
    @GetMapping("/{customerId}/date-range")
    public ResponseEntity<RewardPointReportDTO> getRewardPointsReportByCustomerIdAndDateRange(
            @PathVariable Long customerId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)LocalDate endDate
            ) {
        log.info("START :: calling getRewardPointsReportByCustomerIdAndDateRange(), customerId={}, startDate={}, endDate={}",customerId,startDate,endDate);
        RewardPointReportDTO response = rewardService.getRewardPointsByCustomerIdAndTransactionDateRange(customerId, startDate, endDate);
        log.info("END :: getRewardPointsReportByCustomerIdAndDateRange(), customerId={}, startDate={}, endDate={}",customerId,startDate,endDate);
        return ResponseEntity.ok(response);
    }

}
