package com.co.polimarket.customer;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.concurrent.ExecutionException;

@RestController
@RequestMapping("/customer")
@RequiredArgsConstructor
@Slf4j
public class ControllerRestCustomer {
    private final CustomerService customerService;
    @GetMapping("/list")
    public ResponseEntity<?> listCustomer() throws ExecutionException, InterruptedException {
        List<Customer> customers = customerService.listCustomer();
        if (customers.isEmpty()) {
            return ResponseEntity.ok("No hay clientes registrados.");
        }
        return ResponseEntity.ok(customers);
    }

}
