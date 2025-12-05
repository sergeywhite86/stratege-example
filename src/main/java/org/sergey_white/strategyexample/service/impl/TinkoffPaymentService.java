package org.sergey_white.strategyexample.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.sergey_white.strategyexample.service.PaymentService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service("TINKOFF")
@Slf4j
public class TinkoffPaymentService implements PaymentService {

    @Override
    public void pay(BigDecimal payment) {
        log.info("Tinkoff start payment: {}", payment);
    }
    
}
