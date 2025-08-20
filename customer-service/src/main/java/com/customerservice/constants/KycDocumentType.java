package com.customerservice.constants;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum KycDocumentType {

    AADHAAR,
    PAN,
    PASSPORT,
    VOTER_ID,
    DRIVING_LICENSE;


    @JsonCreator
    public static KycDocumentType fromString(String value) {
        return value == null ? null : KycDocumentType.valueOf(value.toUpperCase());
    }

}
