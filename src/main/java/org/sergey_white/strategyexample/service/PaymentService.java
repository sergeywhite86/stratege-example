package org.sergey_white.strategyexample.service;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public interface PaymentService {
    void pay(BigDecimal payment);
}
