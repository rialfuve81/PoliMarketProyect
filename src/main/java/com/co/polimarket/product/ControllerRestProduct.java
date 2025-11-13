package com.co.polimarket.product;

import com.co.polimarket.customer.Customer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.concurrent.ExecutionException;

@RestController
@RequestMapping("/product")
@RequiredArgsConstructor
@Slf4j
public class ControllerRestProduct {
    private final ProductService productService;
    @GetMapping("/list")
    public ResponseEntity<?> listProduct() throws ExecutionException, InterruptedException {
        List<Product> products = productService.listProduct();
        if (products.isEmpty()) {
            return ResponseEntity.ok("No hay productos registrados.");
        }
        return ResponseEntity.ok(products);
    }
}
