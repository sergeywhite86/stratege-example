package org.sergey_white.strategyexample.service;

import lombok.RequiredArgsConstructor;
import org.sergey_white.strategyexample.enums.Bank;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AppPaymentService {

   private final Map<String, PaymentService> paymentServiceMap;

    public void pay(Bank bankName, BigDecimal payment) {
        paymentServiceMap.get(bankName.name()).pay(payment);
    }

}
