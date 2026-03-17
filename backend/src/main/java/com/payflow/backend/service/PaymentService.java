package com.payflow.backend.service;

import com.payflow.backend.entity.Payment;
import com.payflow.backend.entity.User;
import com.payflow.backend.repository.PaymentRepository;
import com.payflow.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private UserRepository userRepository;

    // Save Payment
    public Payment savePayment(Long userId, Payment payment) {
        User user = userRepository.findById(userId).orElse(null);

        payment.setUser(user);
        payment.setDate(new Date());
        return paymentRepository.save(payment);
    }

    // Get Payment History
    public List<Payment> getPayments(Long userId) {
        return paymentRepository.findByUserId(userId);
    }
}
