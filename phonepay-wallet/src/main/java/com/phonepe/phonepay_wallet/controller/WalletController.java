package com.phonepe.phonepay_wallet.controller;

import com.phonepe.phonepay_wallet.service.WalletService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/wallet")
@RequiredArgsConstructor
@CrossOrigin("*")
public class WalletController {

    private final WalletService walletService;

    @GetMapping("/balance/{upiId}")
    public BigDecimal getBalance(@PathVariable String upiId) {
        return walletService.getWalletBalance(upiId);
    }
}