package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class CustomerControllerTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void ping_shouldReturnPong() {
        ResponseEntity<String> res = restTemplate.getForEntity("/ping", String.class);
        assertThat(res.getStatusCode().is2xxSuccessful()).isTrue();
        assertThat(res.getBody()).isEqualTo("pong");
    }

    @Test
    void getCustomers_shouldReturnSeededList() {
        ResponseEntity<Customer[]> res = restTemplate.getForEntity("/api/customers", Customer[].class);
        assertThat(res.getStatusCode().is2xxSuccessful()).isTrue();
        Customer[] customers = res.getBody();
        assertThat(customers).isNotNull();
        assertThat(customers.length).isGreaterThanOrEqualTo(3);
    }
}
