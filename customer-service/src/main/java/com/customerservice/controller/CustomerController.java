package com.customerservice.controller;

import com.customerservice.dto.APIResponse;
import com.customerservice.dto.CustomerDto;
import com.customerservice.dto.KycUpdateRequest;
import com.customerservice.service.CustomerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/customers")
public class CustomerController {


    private CustomerService customerService;


    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }


    //  http://localhost:8086/api/v1/customers/register


    // ✅ Create Customer
    @PostMapping("/register")
    public ResponseEntity<APIResponse<String>> createCustomer(@RequestBody CustomerDto customerDto) {
        APIResponse<String> response = customerService.createCustomer(customerDto);
        return new ResponseEntity<>(response, HttpStatus.valueOf(response.getStatus()));
    }



        // update customer

        // http://localhost:8086/api/v1/customers/{id}
    @PutMapping("/{id}")
    public ResponseEntity<APIResponse<CustomerDto>> updateCustomer(
            @PathVariable("id") Long id,
            @RequestBody CustomerDto customerDto) {
        APIResponse<CustomerDto> response = customerService.updateCustomer(id, customerDto);
        return new ResponseEntity<>(response, HttpStatus.valueOf(response.getStatus()));
    }


    @GetMapping("/{id}")
    public APIResponse<CustomerDto> getCustomerById(@PathVariable("id") Long customerId) {
        return customerService.getCustomerById(customerId);
    }




       // update kyc

        //  http://localhost:8086/api/v1/customers/{id}/kyc
    @PutMapping("/{id}/kyc")
    public ResponseEntity<APIResponse<CustomerDto>> updateKyc(
            @PathVariable Long id,
            @RequestBody KycUpdateRequest request) {
        APIResponse<CustomerDto> response = customerService.updateKyc(id, request);
        return new ResponseEntity<>(response, HttpStatus.valueOf(response.getStatus()));
    }




       // check kyc status

      //   http://localhost:8086/api/v1/customers/{id}/kyc-status

    @GetMapping("/{id}/kyc-status")
    public ResponseEntity<APIResponse<String>> getKycStatus(@PathVariable Long id) {
        APIResponse<String> response = customerService.getKycStatus(id);
        return new ResponseEntity<>(response, HttpStatus.valueOf(response.getStatus()));
    }
}
