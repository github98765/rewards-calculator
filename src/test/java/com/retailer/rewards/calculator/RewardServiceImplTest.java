package com.retailer.rewards.calculator;

import com.retailer.rewards.calculator.dto.RewardPointReportDTO;
import com.retailer.rewards.calculator.entity.Customer;
import com.retailer.rewards.calculator.entity.Transaction;
import com.retailer.rewards.calculator.exception.ResourceNotFoundException;
import com.retailer.rewards.calculator.repository.CustomerRepository;
import com.retailer.rewards.calculator.repository.TransactionRepository;
import com.retailer.rewards.calculator.service.impl.RewardServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Month;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RewardServiceImplTest {

    @Mock
    private CustomerRepository customerRepository;

    @Mock
    private TransactionRepository transactionRepository;

    @InjectMocks
    private RewardServiceImpl rewardService;

    private Customer customer;
    private Transaction transaction1;
    private Transaction transaction2;

    @BeforeEach
    void setUp() {

        customer = Customer.builder()
                .id(1L)
                .name("Customer1")
                .mobileNumber("9876543210")
                .build();

        transaction1 = Transaction.builder()
                .id(1L)
                .customer(customer)
                .amount(BigDecimal.valueOf(120))
                .transactionDate(LocalDate.of(2025, Month.JANUARY, 10))
                .build();

        transaction2 = Transaction.builder()
                .id(2L)
                .customer(customer)
                .amount(BigDecimal.valueOf(80))
                .transactionDate(LocalDate.of(2025, Month.JANUARY, 20))
                .build();
    }

    @Test
    @DisplayName("Should return reward report for all customers")
    void shouldReturnRewardReportForAllCustomers() {

        when(customerRepository.findAll()).thenReturn(List.of(customer));
        when(transactionRepository.findByCustomerId(1L))
                .thenReturn(List.of(transaction1, transaction2));

        List<RewardPointReportDTO> response =
                rewardService.getAllCustomerRewardPoints();

        assertNotNull(response);
        assertEquals(1, response.size());

        RewardPointReportDTO dto = response.get(0);

        assertEquals(1L, dto.getCustomerId());
        assertEquals("Customer1", dto.getCustomerName());

        //120 = 90 points
        //80 = 30 points
        assertEquals(120, dto.getTotalPoints());

        assertEquals(120,
                dto.getMonthlyPoints().get("JANUARY"));

        verify(customerRepository).findAll();
        verify(transactionRepository).findByCustomerId(1L);
    }

    @Test
    @DisplayName("Should return reward report by customer id")
    void shouldReturnRewardReportByCustomerId() {

        when(customerRepository.findById(1L))
                .thenReturn(Optional.of(customer));

        when(transactionRepository.findByCustomerId(1L))
                .thenReturn(List.of(transaction1));

        RewardPointReportDTO dto =
                rewardService.getRewardPointsByCustomerId(1L);

        assertNotNull(dto);
        assertEquals(1L, dto.getCustomerId());
        assertEquals(90, dto.getTotalPoints());

        verify(customerRepository).findById(1L);
        verify(transactionRepository).findByCustomerId(1L);
    }

    @Test
    @DisplayName("Should throw exception when customer not found")
    void shouldThrowExceptionWhenCustomerNotFound() {

        when(customerRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> rewardService.getRewardPointsByCustomerId(99L));

        verify(customerRepository).findById(99L);

        verify(transactionRepository, never())
                .findByCustomerId(anyLong());
    }

    @Test
    @DisplayName("Should return reward report by customer and date range")
    void shouldReturnRewardReportByCustomerAndDateRange() {

        when(customerRepository.findById(1L))
                .thenReturn(Optional.of(customer));

        when(transactionRepository.findByCustomerIdAndTransactionDateBetween(
                eq(1L),
                any(LocalDate.class),
                any(LocalDate.class)))
                .thenReturn(List.of(transaction1));

        RewardPointReportDTO dto =
                rewardService.getRewardPointsByCustomerIdAndTransactionDateRange(
                        1L,
                        LocalDate.of(2025,1,1),
                        LocalDate.of(2025,1,31));

        assertNotNull(dto);
        assertEquals(90, dto.getTotalPoints());

        verify(transactionRepository)
                .findByCustomerIdAndTransactionDateBetween(
                        eq(1L),
                        any(LocalDate.class),
                        any(LocalDate.class));
    }

    @Test
    @DisplayName("Should return empty list when no customers exist")
    void shouldReturnEmptyList() {

        when(customerRepository.findAll())
                .thenReturn(List.of());

        List<RewardPointReportDTO> response =
                rewardService.getAllCustomerRewardPoints();

        assertNotNull(response);
        assertTrue(response.isEmpty());

        verify(customerRepository).findAll();
        verifyNoInteractions(transactionRepository);
    }

}