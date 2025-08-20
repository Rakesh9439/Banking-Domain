package com.customerservice.service;

import com.customerservice.dto.APIResponse;
import com.customerservice.dto.CustomerDto;
import com.customerservice.dto.KycUpdateRequest;

public interface CustomerService {

    APIResponse<String> createCustomer(CustomerDto customerDto);

    APIResponse<CustomerDto> updateCustomer(Long customerId, CustomerDto customerDto);

    APIResponse<CustomerDto> getCustomerById(Long customerId);

    APIResponse<CustomerDto> updateKyc(Long customerId, KycUpdateRequest request);  // ✅ New method

    APIResponse<String> getKycStatus(Long customerId);   // 👈 KYC Status check method
}
