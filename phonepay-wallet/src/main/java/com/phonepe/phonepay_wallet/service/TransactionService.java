package com.phonepe.phonepay_wallet.service;

import com.phonepe.phonepay_wallet.entity.Transaction;
import com.phonepe.phonepay_wallet.entity.User;
import com.phonepe.phonepay_wallet.entity.Wallet;
import com.phonepe.phonepay_wallet.repository.TransactionRepository;
import com.phonepe.phonepay_wallet.repository.UserRepository;
import com.phonepe.phonepay_wallet.repository.WalletRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final UserRepository userRepository;
    private final WalletRepository walletRepository;
    private final TransactionRepository transactionRepository;

    public String sendMoney(String senderUpi, String receiverUpi, BigDecimal amount) {

        User sender = userRepository.findByUpiId(senderUpi)
                .orElseThrow(() -> new RuntimeException("Sender not found"));

        User receiver = userRepository.findByUpiId(receiverUpi)
                .orElseThrow(() -> new RuntimeException("Receiver not found"));

        Wallet senderWallet = walletRepository.findByUserId(sender.getId())
                .orElseThrow(() -> new RuntimeException("Sender wallet not found"));

        Wallet receiverWallet = walletRepository.findByUserId(receiver.getId())
                .orElseThrow(() -> new RuntimeException("Receiver wallet not found"));

        if(senderWallet.getBalance().compareTo(amount) < 0){
            throw new RuntimeException("Insufficient balance");
        }

        senderWallet.setBalance(senderWallet.getBalance().subtract(amount));
        receiverWallet.setBalance(receiverWallet.getBalance().add(amount));

        walletRepository.save(senderWallet);
        walletRepository.save(receiverWallet);

        Transaction transaction = new Transaction();
        transaction.setSender(sender);
        transaction.setReceiver(receiver);
        transaction.setAmount(amount);
        transaction.setTimestamp(LocalDateTime.now());

        transactionRepository.save(transaction);

        return "Money Sent Successfully";
    }
}