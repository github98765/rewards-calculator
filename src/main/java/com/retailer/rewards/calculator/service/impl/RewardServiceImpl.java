package com.retailer.rewards.calculator.service.impl;

import com.retailer.rewards.calculator.dto.RewardPointReportDTO;
import com.retailer.rewards.calculator.entity.Customer;
import com.retailer.rewards.calculator.entity.Transaction;
import com.retailer.rewards.calculator.exception.ResourceNotFoundException;
import com.retailer.rewards.calculator.repository.CustomerRepository;
import com.retailer.rewards.calculator.repository.TransactionRepository;
import com.retailer.rewards.calculator.service.RewardService;
import com.retailer.rewards.calculator.util.RewardPointsCalculatorUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class RewardServiceImpl implements RewardService {

    private final CustomerRepository customerRepository;
    private final TransactionRepository transactionRepository;



    @Override
    public List<RewardPointReportDTO> getAllCustomerRewardPoints() {
        log.info("START :: calling getAllCustomerRewardPoints()");
        List<Customer> customers = customerRepository.findAll();
        List<RewardPointReportDTO> summaryReport = prepareRewardReportDTOList(customers);
        log.info("END :: getAllCustomerRewardPoints()");
        return summaryReport;
    }

    @Override
    public RewardPointReportDTO getRewardPointsByCustomerId(Long customerId) {
        log.info("START :: calling getRewardPointsByCustomerId()");
        Customer customer = getCustomer(customerId);
        List<Transaction> transactions = transactionRepository.findByCustomerId(customerId);
        RewardPointReportDTO summaryReport = prepareRewardReportDTO(customer, transactions);
        log.info("END :: getRewardPointsByCustomerId()");
        return summaryReport;
    }

    @Override
    public List<RewardPointReportDTO> getRewardPointsByTransactionDateRange(LocalDate start, LocalDate end) {
        log.info("START :: calling getRewardPointsByTransactionDateRange()");
        List<Transaction> transactions = transactionRepository.findByTransactionDateBetween(start, end);
        List<RewardPointReportDTO> summaryReport = prepareRewardReportDTOListForTransactions(transactions);
        log.info("END :: getRewardPointsByTransactionDateRange()");
        return summaryReport;
    }

    @Override
    public RewardPointReportDTO getRewardPointsByCustomerIdAndTransactionDateRange(Long customerId, LocalDate start, LocalDate end) {
        log.info("START :: calling getRewardPointsByCustomerIdAndTransactionDateRange()");
        Customer customer = getCustomer(customerId);
        List<Transaction> transactions = transactionRepository.findByCustomerIdAndTransactionDateBetween(customerId, start, end);
        RewardPointReportDTO summaryReport = prepareRewardReportDTO(customer, transactions);
        log.info("END :: getRewardPointsByCustomerIdAndTransactionDateRange()");
        return summaryReport;
    }

    private Customer getCustomer(Long customerId){
        return customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer Id " + customerId + " not found"));
    }

    private List<RewardPointReportDTO> prepareRewardReportDTOList(List<Customer> customers){
        List<RewardPointReportDTO> rewardReportDTOList = new ArrayList<>();
        for(Customer customer : customers){
            List<Transaction> transactions = transactionRepository.findByCustomerId(customer.getId());
            RewardPointReportDTO rewardReportDTO = prepareRewardReportDTO(customer, transactions);
            rewardReportDTOList.add(rewardReportDTO);
        }

        return rewardReportDTOList;
    }
    private RewardPointReportDTO prepareRewardReportDTO(Customer customer, List<Transaction> transactions){
        Map<String, Integer> monthlyPointsMap = new HashMap<>();
        int totalPoints = 0;

        for(Transaction transaction : transactions){
            int points = RewardPointsCalculatorUtil.calculateRewardPoints(transaction.getAmount());

            if(null != transaction.getTransactionDate() && transaction.getTransactionDate().getMonth() != null){
                String month = transaction.getTransactionDate().getMonth().toString();
                if(monthlyPointsMap.get(month) != null){
                    monthlyPointsMap.put(month, points + monthlyPointsMap.get(month));
                }else{
                    monthlyPointsMap.put(month, points);
                }
                totalPoints += points;
            }
        }

        return RewardPointReportDTO.builder()
                .customerId(customer.getId())
                .customerName(customer.getName())
                .mobileNumber(customer.getMobileNumber())
                .monthlyPoints(monthlyPointsMap)
                .totalPoints(totalPoints)
                .build();
    }

    private List<RewardPointReportDTO> prepareRewardReportDTOListForTransactions(List<Transaction> transactions) {

        Map<Customer, List<Transaction>> transactionMap =
                transactions.stream()
                        .collect(Collectors.groupingBy(Transaction::getCustomer));

        List<RewardPointReportDTO> reports = new ArrayList<>();

        for (Map.Entry<Customer, List<Transaction>> entry : transactionMap.entrySet()) {

            reports.add(prepareRewardReportDTO(
                    entry.getKey(),
                    entry.getValue()));
        }

        return reports;
    }
}
