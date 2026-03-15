package com.phonepe.phonepay_wallet.controller;

import com.phonepe.phonepay_wallet.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/transaction")
@RequiredArgsConstructor
@CrossOrigin("*")
public class TransactionController {

    private final TransactionService transactionService;

    @PostMapping("/send")
    public String sendMoney(
            @RequestParam String senderUpi,
            @RequestParam String receiverUpi,
            @RequestParam BigDecimal amount){

        return transactionService.sendMoney(senderUpi, receiverUpi, amount);
    }
}