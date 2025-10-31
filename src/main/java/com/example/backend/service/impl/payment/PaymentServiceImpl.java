package com.example.backend.service.impl.payment;

import com.example.backend.dto.PaymentDto;
import com.example.backend.entity.Enrollment;
import com.example.backend.entity.Payment;
import com.example.backend.repository.EnrollmentRepo;
import com.example.backend.repository.PaymentRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepo paymentRepo;
    private final EnrollmentRepo enrollmentRepo;

    @Override
    public List<Payment> findAllPayments() {
        return paymentRepo.findAll();
    }

    @Override
    public PaymentDto createPayment(PaymentDto dto) {
        Enrollment enrollment = enrollmentRepo.findById(dto.getEnrollmentId())
                .orElseThrow(() -> new RuntimeException("Enrollment not found"));

        Payment payment = new Payment();
        payment.setEnrollment(enrollment);
        payment.setAmount(dto.getAmount());
        payment.setMethod(dto.getMethod());
        payment.setEnrollmentDate(
                dto.getEnrollmentDate() != null ? dto.getEnrollmentDate() : new Date()
        );

        Payment saved = paymentRepo.save(payment);

        PaymentDto response = new PaymentDto();
        response.setId(saved.getId());
        response.setEnrollmentId(saved.getEnrollment().getId());
        response.setAmount(saved.getAmount());
        response.setMethod(saved.getMethod());
        response.setEnrollmentDate(saved.getEnrollmentDate());

        return response;
    }

    @Override
    public void deletePayment(UUID id) {
        paymentRepo.deleteById(id);
    }
}
