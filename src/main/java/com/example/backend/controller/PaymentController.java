package com.example.backend.controller;

import com.example.backend.dto.PaymentDto;
import com.example.backend.service.impl.payment.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/payment")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/add")
    public ResponseEntity<?> addPayment(@RequestBody PaymentDto dto) {
        try {
            PaymentDto created = paymentService.createPayment(dto);
            return ResponseEntity.ok("✅ Payment created successfully! ID: " + created.getId());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("❌ Error: " + e.getMessage());
        }
    }

    @GetMapping("/get")
    public ResponseEntity<?> getAllPayments() {
        return ResponseEntity.ok(paymentService.findAllPayments());
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deletePayment(@PathVariable UUID id) {
        paymentService.deletePayment(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
