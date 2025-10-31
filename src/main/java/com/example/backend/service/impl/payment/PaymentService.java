package com.example.backend.service.impl.payment;

import com.example.backend.dto.PaymentDto;
import com.example.backend.entity.Payment;

import java.util.List;
import java.util.UUID;

public interface PaymentService {
    List<Payment> findAllPayments();
    PaymentDto createPayment(PaymentDto paymentDto);
    void deletePayment(UUID id);
}
