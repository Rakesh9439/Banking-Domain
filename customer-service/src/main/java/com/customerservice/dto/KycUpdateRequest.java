package com.customerservice.dto;

public class KycUpdateRequest {

    private String kycDocumentType;     // e.g. AADHAAR, PAN, VOTER_ID
    private String kycDocumentNumber;   // e.g. 1234-5678-9012
    private String kycStatus;           // e.g. VERIFIED, REJECTED, PENDING


    public String getKycDocumentType() {
        return kycDocumentType;
    }

    public void setKycDocumentType(String kycDocumentType) {
        this.kycDocumentType = kycDocumentType;
    }

    public String getKycDocumentNumber() {
        return kycDocumentNumber;
    }

    public void setKycDocumentNumber(String kycDocumentNumber) {
        this.kycDocumentNumber = kycDocumentNumber;
    }

    public String getKycStatus() {
        return kycStatus;
    }

    public void setKycStatus(String kycStatus) {
        this.kycStatus = kycStatus;
    }
}
