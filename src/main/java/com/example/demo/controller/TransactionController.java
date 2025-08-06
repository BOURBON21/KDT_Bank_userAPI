package com.example.demo.controller;

import com.example.demo.dto.TransactionResponse;
import com.example.demo.entity.Transaction;
import com.example.demo.repository.TransactionRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionRepository transactionRepository;

    public TransactionController(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    // 특정 계좌의 거래내역 조회
    @GetMapping("/fullInquiryTransactions_account_{accountId}")
    public List<TransactionResponse> getTransactionsByAccount(@PathVariable("accountId") Integer accountId) {
        return transactionRepository.findByAccountNumber(accountId).stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    // 단일 거래내역 상세 조회
    @GetMapping("/fullInquiryTransaction_user_{transactionId}")
    public TransactionResponse getTransactionById(@PathVariable("transactionId") Integer transactionId) {
        Transaction transaction = transactionRepository.findById(transactionId)
                .orElseThrow(() -> new RuntimeException("해당 거래내역을 찾을 수 없습니다."));
        return convertToResponse(transaction);
    }

    // 신규 거래 기록 생성
    @PostMapping("/registerTransaction")
    public TransactionResponse createTransaction(@RequestBody Transaction transaction) {
        transactionRepository.save(transaction);
        return convertToResponse(transaction);
    }

    private TransactionResponse convertToResponse(Transaction t) {
        TransactionResponse dto = new TransactionResponse();
        dto.setTransactionId(t.getTransactionId());
        dto.setTransactionDate(t.getTransactionDate());
        dto.setTransactionType(t.getTransactionType());
        dto.setAmount(t.getAmount());
        dto.setDescription(t.getDescription());
        dto.setBalanceAfterTransaction(t.getBalanceAfterTransaction());
        dto.setChannel(t.getChannel());
        return dto;
    }
}
