package com.example.demo.controller;

import com.example.demo.dto.AccountResponse;
import com.example.demo.entity.Account;
import com.example.demo.repository.AccountRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountRepository accountRepository;

    public AccountController(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    // 특정 고객의 계좌 전체 조회
    @GetMapping("/fullInquiryAccounts_user_{customerId}")
    public List<AccountResponse> getAccountsByCustomer(@PathVariable("customerId") Integer customerId) {
        return accountRepository.findByCustomerId(customerId).stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    // 단일 계좌 상세 조회
    @GetMapping("/fullInquiryAccount_user_{accountId}")
    public AccountResponse getAccountById(@PathVariable("accountId") Integer accountId) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("해당 계좌를 찾을 수 없습니다."));
        return convertToResponse(account);
    }

    // 신규 계좌 개설
    @PostMapping("/registerAccount")
    public AccountResponse createAccount(@RequestBody Account account) {
        accountRepository.save(account);
        return convertToResponse(account);
    }

    // 계좌 상태 변경
    @PutMapping("/updateAccountStatus_user_{accountId}")
    public AccountResponse updateAccountStatus(@PathVariable("accountId") Integer accountId,
                                               @RequestParam("status") Account.Status status) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("해당 계좌를 찾을 수 없습니다."));
        account.setStatus(status);
        accountRepository.save(account);
        return convertToResponse(account);
    }

    private AccountResponse convertToResponse(Account account) {
        AccountResponse dto = new AccountResponse();
        dto.setAccountNumber(account.getAccountNumber());
        dto.setProductName(account.getProductName());
        dto.setAmount(account.getAmount());
        dto.setStatus(account.getStatus() != null ? account.getStatus().name() : "ACTIVE");
        dto.setProductType(account.getProductType() != null ? account.getProductType().name() : "UNKNOWN");
        return dto;
    }
}
