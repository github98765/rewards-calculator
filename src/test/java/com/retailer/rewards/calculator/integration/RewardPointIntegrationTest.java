package com.retailer.rewards.calculator.integration;

import com.retailer.rewards.calculator.entity.Customer;
import com.retailer.rewards.calculator.entity.Transaction;
import com.retailer.rewards.calculator.repository.CustomerRepository;
import com.retailer.rewards.calculator.repository.TransactionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.client.RestTestClient;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.WebApplicationContext;

import java.math.BigDecimal;
import java.time.LocalDate;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class RewardPointIntegrationTest {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private WebApplicationContext context;

    private RestTestClient restTestClient;
    //private WebTestClient restTestClient;
    private Customer customer1;
    private Customer customer2;

    @BeforeEach
    void setUp() {

        MockMvc mockMvc = MockMvcBuilders
                .webAppContextSetup(context)
                .build();

        restTestClient = RestTestClient
                .bindTo(mockMvc)
                .build();

        transactionRepository.deleteAll();
        transactionRepository.flush();
        customerRepository.deleteAll();
        customerRepository.flush();

        customer1 = customerRepository.save(
                Customer.builder()
                        .name("customer1")
                        .mobileNumber("9876543210")
                        .build());

        customer2 = customerRepository.save(
                Customer.builder()
                        .name("customer2")
                        .mobileNumber("9876543211")
                        .build());

        // ===========================
        // customer1
        // ===========================

        createTransaction(customer1,
                BigDecimal.valueOf(120),
                LocalDate.of(2026,4,5));

        createTransaction(customer1,
                BigDecimal.valueOf(75),
                LocalDate.of(2026,4,20));

        createTransaction(customer1,
                BigDecimal.valueOf(90),
                LocalDate.of(2026,5,8));

        createTransaction(customer1,
                BigDecimal.valueOf(180),
                LocalDate.of(2026,5,18));

        createTransaction(customer1,
                BigDecimal.valueOf(130),
                LocalDate.of(2026,6,10));

        createTransaction(customer1,
                BigDecimal.valueOf(220),
                LocalDate.of(2026,6,22));


        // ===========================
        // customer2
        // ===========================

        createTransaction(customer2,
                BigDecimal.valueOf(60),
                LocalDate.of(2026,4,4));

        createTransaction(customer2,
                BigDecimal.valueOf(150),
                LocalDate.of(2026,4,25));

        createTransaction(customer2,
                BigDecimal.valueOf(110),
                LocalDate.of(2026,5,9));

        createTransaction(customer2,
                BigDecimal.valueOf(95),
                LocalDate.of(2026,5,21));

        createTransaction(customer2,
                BigDecimal.valueOf(200),
                LocalDate.of(2026,6,6));

        createTransaction(customer2,
                BigDecimal.valueOf(85),
                LocalDate.of(2026,6,28));
    }

    private void createTransaction(Customer customer,
                                   BigDecimal amount,
                                   LocalDate transactionDate) {

        transactionRepository.save(
                Transaction.builder()
                        .customer(customer)
                        .amount(amount)
                        .transactionDate(transactionDate)
                        .build());
    }

    @Test
    @DisplayName("Application Context Loads")
    void contextLoads() {

    }

    @Test
    @DisplayName("Should return all customer reward points")
    void shouldReturnAllCustomerRewardPoints() {

        restTestClient.get()
                .uri("/api/rewards")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$").isArray()
                .jsonPath("$.length()").isEqualTo(2)

                // customer1
                .jsonPath("$[0].customerName").exists()
                .jsonPath("$[0].customerId").exists()
                .jsonPath("$[0].mobileNumber").exists()
                .jsonPath("$[0].monthlyPoints").exists()
                .jsonPath("$[0].totalPoints").exists()

                // customer2
                .jsonPath("$[1].customerName").exists()
                .jsonPath("$[1].customerId").exists()
                .jsonPath("$[1].mobileNumber").exists()
                .jsonPath("$[1].monthlyPoints").exists()
                .jsonPath("$[1].totalPoints").exists();
    }

    @Test
    @DisplayName("Should return reward points for valid customer")
    void shouldReturnRewardPointsByCustomerId() {

        restTestClient.get()
                .uri("/api/rewards/{id}", customer1.getId())
                .exchange()
                .expectStatus().isOk()
                .expectBody()

                .jsonPath("$.customerId").isEqualTo(customer1.getId().intValue())
                .jsonPath("$.customerName").isEqualTo("customer1")
                .jsonPath("$.mobileNumber").isEqualTo("9876543210")

                .jsonPath("$.monthlyPoints.APRIL").isEqualTo(115)
                .jsonPath("$.monthlyPoints.MAY").isEqualTo(250)
                .jsonPath("$.monthlyPoints.JUNE").isEqualTo(400)

                .jsonPath("$.totalPoints").isEqualTo(765);
    }

    @Test
    @DisplayName("Should return reward points for second customer")
    void shouldReturnRewardPointsForSecondCustomer() {

        restTestClient.get()
                .uri("/api/rewards/{id}", customer2.getId())
                .exchange()
                .expectStatus().isOk()
                .expectBody()

                .jsonPath("$.customerId").isEqualTo(customer2.getId().intValue())
                .jsonPath("$.customerName").isEqualTo("customer2")
                .jsonPath("$.mobileNumber").isEqualTo("9876543211")

                .jsonPath("$.monthlyPoints.APRIL").isEqualTo(160)
                .jsonPath("$.monthlyPoints.MAY").isEqualTo(115)
                .jsonPath("$.monthlyPoints.JUNE").isEqualTo(285)

                .jsonPath("$.totalPoints").isEqualTo(560);
    }

    @Test
    @DisplayName("Should return 404 when customer not found")
    void shouldReturn404ForInvalidCustomer() {

        restTestClient.get()
                .uri("/api/rewards/{id}", 99999L)
                .exchange()
                .expectStatus().isNotFound();
    }

    @Test
    @DisplayName("Should return reward points for April only")
    void shouldReturnRewardPointsForAprilOnly() {

        restTestClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/rewards/date-range")
                        .queryParam("startDate", "2026-04-01")
                        .queryParam("endDate", "2026-04-30")
                        .build())
                .exchange()
                .expectStatus().isOk()
                .expectBody()

                .jsonPath("$").isArray()
                .jsonPath("$.length()").isEqualTo(2);
    }

    @Test
    @DisplayName("Should return reward points for May only")
    void shouldReturnRewardPointsForMayOnly() {

        restTestClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/rewards/date-range")
                        .queryParam("startDate", "2026-05-01")
                        .queryParam("endDate", "2026-05-31")
                        .build())
                .exchange()
                .expectStatus().isOk()
                .expectBody()

                .jsonPath("$").isArray()
                .jsonPath("$.length()").isEqualTo(2);
    }

    @Test
    @DisplayName("Should return reward points for June only")
    void shouldReturnRewardPointsForJuneOnly() {

        restTestClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/rewards/date-range")
                        .queryParam("startDate", "2026-06-01")
                        .queryParam("endDate", "2026-06-30")
                        .build())
                .exchange()
                .expectStatus().isOk()
                .expectBody()

                .jsonPath("$").isArray()
                .jsonPath("$.length()").isEqualTo(2);
    }

    @Test
    @DisplayName("Should return reward points for customer within April date range")
    void shouldReturnRewardPointsByCustomerAndAprilDateRange() {

        restTestClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/rewards/{id}/date-range")
                        .queryParam("startDate", "2026-04-01")
                        .queryParam("endDate", "2026-04-30")
                        .build(customer1.getId()))
                .exchange()
                .expectStatus().isOk()
                .expectBody()

                .jsonPath("$.customerId")
                .isEqualTo(customer1.getId().intValue())

                .jsonPath("$.customerName")
                .isEqualTo("customer1")

                .jsonPath("$.monthlyPoints.APRIL")
                .isEqualTo(115)

                .jsonPath("$.totalPoints")
                .isEqualTo(115);
    }

    @Test
    @DisplayName("Should return reward points for customer within May date range")
    void shouldReturnRewardPointsByCustomerAndMayDateRange() {

        restTestClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/rewards/{id}/date-range")
                        .queryParam("startDate", "2026-05-01")
                        .queryParam("endDate", "2026-05-31")
                        .build(customer1.getId()))
                .exchange()
                .expectStatus().isOk()
                .expectBody()

                .jsonPath("$.monthlyPoints.MAY")
                .isEqualTo(250)

                .jsonPath("$.totalPoints")
                .isEqualTo(250);
    }

    @Test
    @DisplayName("Should return reward points for customer within June date range")
    void shouldReturnRewardPointsByCustomerAndJuneDateRange() {

        restTestClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/rewards/{id}/date-range")
                        .queryParam("startDate", "2026-06-01")
                        .queryParam("endDate", "2026-06-30")
                        .build(customer1.getId()))
                .exchange()
                .expectStatus().isOk()
                .expectBody()

                .jsonPath("$.monthlyPoints.JUNE")
                .isEqualTo(400)

                .jsonPath("$.totalPoints")
                .isEqualTo(400);
    }

    @Test
    @DisplayName("Should return reward points for complete quarter")
    void shouldReturnRewardPointsForQuarter() {

        restTestClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/rewards/{id}/date-range")
                        .queryParam("startDate", "2026-04-01")
                        .queryParam("endDate", "2026-06-30")
                        .build(customer1.getId()))
                .exchange()
                .expectStatus().isOk()
                .expectBody()

                .jsonPath("$.monthlyPoints.APRIL")
                .isEqualTo(115)

                .jsonPath("$.monthlyPoints.MAY")
                .isEqualTo(250)

                .jsonPath("$.monthlyPoints.JUNE")
                .isEqualTo(400)

                .jsonPath("$.totalPoints")
                .isEqualTo(765);
    }

    @Test
    @DisplayName("Should return empty monthly points when no transactions exist in date range")
    void shouldReturnEmptyRewardForFutureDateRange() {

        restTestClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/rewards/{id}/date-range")
                        .queryParam("startDate", "2030-01-01")
                        .queryParam("endDate", "2030-12-31")
                        .build(customer1.getId()))
                .exchange()
                .expectStatus().isOk()
                .expectBody()

                .jsonPath("$.monthlyPoints").isMap()
                .jsonPath("$.totalPoints").isEqualTo(0);
    }

    @Test
    @DisplayName("Should return Bad Request for invalid date format")
    void shouldReturn400ForInvalidDate() {

        restTestClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/rewards/date-range")
                        .queryParam("startDate", "abc")
                        .queryParam("endDate", "2026-06-30")
                        .build())
                .exchange()
                .expectStatus().isBadRequest();
    }

}