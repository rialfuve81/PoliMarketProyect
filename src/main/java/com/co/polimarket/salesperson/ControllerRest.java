package com.co.polimarket.salesperson;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.ExecutionException;

@RestController
@RequestMapping("/salesperson")
@RequiredArgsConstructor
@Slf4j
public class ControllerRest {
    @Autowired SalespersonService salespersonService;
    @PostMapping("/create")
    public ResponseEntity<?> createSalesperson(@Valid @RequestBody Salesperson salesperson){
        System.out.println("PASO POR ACA" + salesperson.getNombre());
        SalespersonDTO sales = salespersonService.createSalesperson(salesperson);
        return ResponseEntity.ok(sales);
    }
    @SneakyThrows
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody SalespersonDTO salespersonDTO) throws ExecutionException, InterruptedException {
        System.out.println("PASO POR ACA" + salespersonDTO.getUsername());
        Salesperson salesperson = salespersonService.login(salespersonDTO);
        if (salesperson == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Usuario o Credenciales invalidas");
        }

        return ResponseEntity.ok(salesperson);
    }
}
