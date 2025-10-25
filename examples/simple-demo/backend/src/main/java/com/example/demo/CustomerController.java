package com.example.demo;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@RestController
public class CustomerController {
    private static final List<Customer> CUSTOMERS = new ArrayList<>();
    private static final AtomicInteger ID_SEQ = new AtomicInteger(1);

    static {
        CUSTOMERS.add(new Customer(ID_SEQ.getAndIncrement(), "Alice Example", "alice@example.com"));
        CUSTOMERS.add(new Customer(ID_SEQ.getAndIncrement(), "Bob Sample", "bob@example.com"));
        CUSTOMERS.add(new Customer(ID_SEQ.getAndIncrement(), "Carol Demo", "carol@example.com"));
    }

    @GetMapping("/ping")
    public String ping() {
        return "pong";
    }

    @GetMapping("/api/customers")
    public List<Customer> getCustomers() {
        return CUSTOMERS;
    }

    @PostMapping("/api/customers")
    public Customer addCustomer(@RequestBody Customer c) {
        c.setId(ID_SEQ.getAndIncrement());
        CUSTOMERS.add(c);
        return c;
    }
}
