package com.payflow.backend.controller;

import com.payflow.backend.entity.Payment;
import com.payflow.backend.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payment")
@CrossOrigin(origins = "*")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    // Save payment after success
    @PostMapping("/save/{userId}")
    public Payment savePayment(@PathVariable Long userId, @RequestBody Payment payment) {
        return paymentService.savePayment(userId, payment);
    }

    // Get payment history
    @GetMapping("/history/{userId}")
    public List<Payment> getPayments(@PathVariable Long userId) {
        return paymentService.getPayments(userId);
    }
}
