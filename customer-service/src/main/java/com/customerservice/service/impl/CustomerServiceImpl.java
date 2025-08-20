package com.customerservice.service.impl;

import com.customerservice.constants.KycDocumentType;
import com.customerservice.constants.KycStatus;
import com.customerservice.dto.APIResponse;
import com.customerservice.dto.CustomerDto;
import com.customerservice.dto.KycUpdateRequest;
import com.customerservice.entity.Customer;
import com.customerservice.repository.CustomerRepository;
import com.customerservice.service.CustomerService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class CustomerServiceImpl implements CustomerService {

    private CustomerRepository customerRepository;

    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public APIResponse<String> createCustomer(CustomerDto customerDto) {
         if (customerRepository.existsByEmail(customerDto.getEmail())){
             APIResponse response = new APIResponse<>();
             response.setMessage("Customer creation failed !");
             response.setStatus(500);
             response.setTimestamp(LocalDateTime.now());
             response.setData("Customer with Email" + customerDto.getEmail() + "already exists");
             return response;
         }



        // Null check for DTO itself
        if (customerDto == null) {
            throw new IllegalArgumentException("customer  data cannot be null");
        }


        // ✅ Convert DTO → Entity
        Customer customer = new Customer();
        customer.setFirstName(customerDto.getFirstName());
        customer.setLastName(customerDto.getLastName());
        customer.setEmail(customerDto.getEmail());
        customer.setPhone(customerDto.getPhone());
        customer.setAddress(customerDto.getAddress());
        customer.setKycDocumentType(customerDto.getKycDocumentType());
        customer.setKycDocumentNumber(customerDto.getKycDocumentNumber());
        //customer.setKycStatus(customerDto.getKycStatus());


        // ✅ Default kycStatus = PENDING agar null aaye
        if (customerDto.getKycStatus() == null) {
            customer.setKycStatus(KycStatus.PENDING);
        } else {
            customer.setKycStatus(customerDto.getKycStatus());
        }

        // ✅ Save entity
        Customer savedCustomer = customerRepository.save(customer);

        // ✅ Convert Entity → DTO
        CustomerDto savedDto = new CustomerDto();
        savedDto.setCustomerId(savedCustomer.getCustomerId());
        savedDto.setFirstName(savedCustomer.getFirstName());
        savedDto.setLastName(savedCustomer.getLastName());
        savedDto.setEmail(savedCustomer.getEmail());
        savedDto.setPhone(savedCustomer.getPhone());
        savedDto.setAddress(savedCustomer.getAddress());
        savedDto.setKycDocumentType(savedCustomer.getKycDocumentType());
        savedDto.setKycDocumentNumber(savedCustomer.getKycDocumentNumber());
        savedDto.setKycStatus(savedCustomer.getKycStatus());
        savedDto.setCreatedAt(savedCustomer.getCreatedAt());
        savedDto.setUpdatedAt(savedCustomer.getUpdatedAt());


        if(savedCustomer == null){
            throw new RuntimeException("menuitem added faild");
        }

        APIResponse response = new APIResponse<>();
        response.setMessage("customer registerd successfully");
        response.setStatus(201);
        response.setData(savedDto);
        response.setTimestamp(LocalDateTime.now());



        return response;
    }

    @Override
    public APIResponse<CustomerDto> updateCustomer(Long customerId, CustomerDto customerDto) {

        APIResponse<CustomerDto> response = new APIResponse<>();

        // ✅ Check customer exists
        Customer existingCustomer = customerRepository.findById(customerId)
                .orElse(null);


        if (existingCustomer == null) {
            response.setMessage("Customer not found with ID: " + customerId);
            response.setStatus(404);
            response.setData(null);
            response.setTimestamp(LocalDateTime.now());
            return response;
        }


        // ✅ Update fields
        existingCustomer.setFirstName(customerDto.getFirstName());
        existingCustomer.setLastName(customerDto.getLastName());
        existingCustomer.setEmail(customerDto.getEmail());
        existingCustomer.setPhone(customerDto.getPhone());
        existingCustomer.setAddress(customerDto.getAddress());
        existingCustomer.setKycDocumentType(customerDto.getKycDocumentType());
        existingCustomer.setKycDocumentNumber(customerDto.getKycDocumentNumber());

        // Agar client ne kycStatus diya hai to update karen, warna jo DB me hai wo rehne do
        if (customerDto.getKycStatus() != null) {
            existingCustomer.setKycStatus(customerDto.getKycStatus());
        }

        existingCustomer.setUpdatedAt(LocalDateTime.now());

        // ✅ Save updated entity
        Customer updatedCustomer = customerRepository.save(existingCustomer);

        // ✅ Convert Entity → DTO
        CustomerDto updatedDto = new CustomerDto();
        updatedDto.setCustomerId(updatedCustomer.getCustomerId());
        updatedDto.setFirstName(updatedCustomer.getFirstName());
        updatedDto.setLastName(updatedCustomer.getLastName());
        updatedDto.setEmail(updatedCustomer.getEmail());
        updatedDto.setPhone(updatedCustomer.getPhone());
        updatedDto.setAddress(updatedCustomer.getAddress());
        updatedDto.setKycDocumentType(updatedCustomer.getKycDocumentType());
        updatedDto.setKycDocumentNumber(updatedCustomer.getKycDocumentNumber());
        updatedDto.setKycStatus(updatedCustomer.getKycStatus());
        updatedDto.setCreatedAt(updatedCustomer.getCreatedAt());
        updatedDto.setUpdatedAt(updatedCustomer.getUpdatedAt());



//        // ✅ DTO ko JSON string me convert karna
//        String jsonData;
//        try {
//            jsonData = new com.fasterxml.jackson.databind.ObjectMapper().writeValueAsString(updatedDto);
//        } catch (Exception e) {
//            jsonData = "Error converting customer to JSON";
//        }

       // ✅ API Response

         new APIResponse();
        response.setMessage("Customer updated successfully");
        response.setStatus(200);
        response.setData(updatedDto); // yaha DTO bhi bhej sakte ho
        response.setTimestamp(LocalDateTime.now());

        return response;



    }

    @Override
    public APIResponse<CustomerDto> getCustomerById(Long customerId) {

        Optional<Customer> customerOpt = customerRepository.findById(customerId);
        if (customerOpt.isEmpty()) {
            APIResponse<CustomerDto> response = new APIResponse<>();
            response.setMessage("Customer not found with ID " + customerId);
            response.setStatus(404);
            response.setTimestamp(LocalDateTime.now());
            response.setData(null);
            return response;


        }
        Customer customer = customerOpt.get();

        // ✅ Convert Entity → DTO
        CustomerDto dto = new CustomerDto();
        dto.setCustomerId(customer.getCustomerId());
        dto.setFirstName(customer.getFirstName());
        dto.setLastName(customer.getLastName());
        dto.setEmail(customer.getEmail());
        dto.setPhone(customer.getPhone());
        dto.setAddress(customer.getAddress());
        dto.setKycDocumentType(customer.getKycDocumentType());
        dto.setKycDocumentNumber(customer.getKycDocumentNumber());
        dto.setKycStatus(customer.getKycStatus());
        dto.setCreatedAt(customer.getCreatedAt());
        dto.setUpdatedAt(customer.getUpdatedAt());

        APIResponse<CustomerDto> response = new APIResponse<>();
        response.setMessage("Customer fetched successfully");
        response.setStatus(200);
        response.setTimestamp(LocalDateTime.now());
        response.setData(dto);

        return response;

    }

    @Override
    public APIResponse<CustomerDto> updateKyc(Long customerId, KycUpdateRequest request) {

        Optional<Customer> customerOpt = customerRepository.findById(customerId);

        if (customerOpt.isEmpty()) {
            APIResponse<CustomerDto> response = new APIResponse<>();
            response.setMessage("Customer not found");
            response.setStatus(404);
            response.setTimestamp(LocalDateTime.now());
            response.setData(null);
            return response;


        }

        Customer customer = customerOpt.get();

        try {
            // String → Enum conversion
            customer.setKycDocumentType(KycDocumentType.valueOf(request.getKycDocumentType().toUpperCase()));
            customer.setKycDocumentNumber(request.getKycDocumentNumber());
            customer.setKycStatus(KycStatus.valueOf(request.getKycStatus().toUpperCase()));
        } catch (IllegalArgumentException e) {
            APIResponse<CustomerDto> response = new APIResponse<>();
            response.setStatus(400);
            response.setMessage("Invalid KYC Document Type or Status provided");
            response.setTimestamp(LocalDateTime.now());
            return response;
        }

        Customer updatedCustomer = customerRepository.save(customer);

        // ✅ Convert to DTO
        CustomerDto dto = new CustomerDto();
        dto.setCustomerId(updatedCustomer.getCustomerId());
        dto.setFirstName(updatedCustomer.getFirstName());
        dto.setLastName(updatedCustomer.getLastName());
        dto.setEmail(updatedCustomer.getEmail());
        dto.setPhone(updatedCustomer.getPhone());
        dto.setAddress(updatedCustomer.getAddress());
        dto.setKycDocumentType(updatedCustomer.getKycDocumentType());
        dto.setKycDocumentNumber(updatedCustomer.getKycDocumentNumber());
        dto.setKycStatus(updatedCustomer.getKycStatus());
        dto.setCreatedAt(updatedCustomer.getCreatedAt());
        dto.setUpdatedAt(updatedCustomer.getUpdatedAt());

        APIResponse<CustomerDto> response = new APIResponse<>();
        response.setStatus(200);
        response.setMessage("KYC updated successfully");
        response.setData(dto);
        response.setTimestamp(LocalDateTime.now());

        return response;
    }

    @Override
    public APIResponse<String> getKycStatus(Long customerId) {

        Optional<Customer> customerOpt = customerRepository.findById(customerId);

        if (!customerOpt.isPresent()) {
            APIResponse<String> response = new APIResponse<>();
            response.setStatus(404);
            response.setMessage("Customer not found with ID: " + customerId);
            response.setTimestamp(LocalDateTime.now());
            return response;
        }

        Customer customer = customerOpt.get();

        APIResponse<String> response = new APIResponse<>();
        response.setStatus(200);
        response.setMessage("KYC status fetched successfully");
        response.setData(customer.getKycStatus().name());  // e.g. PENDING / VERIFIED / REJECTED
        response.setTimestamp(LocalDateTime.now());

        return response;

    }
}
