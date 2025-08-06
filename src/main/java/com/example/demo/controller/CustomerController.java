package com.example.demo.controller;

import com.example.demo.dto.CustomerRequest;
import com.example.demo.dto.CustomerResponse;
import com.example.demo.entity.Customer;
import com.example.demo.repository.CustomerRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerRepository customerRepository;

    public CustomerController(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    // 모든 고객 조회
    @GetMapping("/fullInquiryCustomers")
    public List<CustomerResponse> getAllCustomers() {
        return customerRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    // 특정 고객 조회
    @GetMapping("/fullInquiryCustomer_user_{id}")
    public CustomerResponse getCustomerById(@PathVariable("id") Integer id) {
        return customerRepository.findById(id)
                .map(this::convertToResponse)
                .orElseThrow(() -> new RuntimeException("해당 고객을 찾을 수 없습니다."));
    }

    // 신규 고객 등록
    @PostMapping("/registerCustomer")
    public CustomerResponse createCustomer(@RequestBody CustomerRequest request) {
        Customer customer = new Customer();
        customer.setName(request.getName());
        customer.setEmail(request.getEmail());
        customer.setPhone(request.getPhone());
        customerRepository.save(customer);
        return convertToResponse(customer);
    }

    // 고객 정보 수정
    @PutMapping("/updateCustomer_user_{id}")
    public CustomerResponse updateCustomer(@PathVariable("id") Integer id, @RequestBody CustomerRequest request) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("해당 고객을 찾을 수 없습니다."));
        customer.setName(request.getName());
        customer.setEmail(request.getEmail());
        customer.setPhone(request.getPhone());
        customerRepository.save(customer);
        return convertToResponse(customer);
    }

    // 고객 삭제
    @DeleteMapping("/deleteCustomer_user_{id}")
    public String deleteCustomer(@PathVariable("id") Integer id) {
        customerRepository.deleteById(id);
        return "고객 삭제 완료";
    }

    private CustomerResponse convertToResponse(Customer customer) {
        CustomerResponse dto = new CustomerResponse();
        dto.setId(customer.getId());
        dto.setName(customer.getName());
        dto.setEmail(customer.getEmail());
        dto.setPhone(customer.getPhone());
        return dto;
    }
}
