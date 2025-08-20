package com.customerservice.repository;

import com.customerservice.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {


    // Find customer by email (unique)
    Customer findByEmail(String email);
    boolean existsByEmail(String email);

    // Check if customer exists by phone
    boolean existsByPhone(String phone);

    // Find by KYC document number
    Customer findByKycDocumentNumber(String kycDocumentNumber);

    // Check if combination of documentType and number exists
    boolean existsByKycDocumentTypeAndKycDocumentNumber(String type, String number);
}