package org.sergey_white.strategyexample.controller;

import lombok.RequiredArgsConstructor;
import org.sergey_white.strategyexample.enums.Bank;
import org.sergey_white.strategyexample.service.AppPaymentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
@RequestMapping("api/v1/payment")
@RequiredArgsConstructor
public class PaymentController {

    private final AppPaymentService paymentService;

    @GetMapping
    public ResponseEntity<String> pay(Bank bankName, BigDecimal payment) {
        paymentService.pay(bankName, payment);
        return ResponseEntity.ok().build();
    }

}
