package com.humanfhir.enums;

public enum ResourceTypeEnum {
    PATIENT("patient"),
    PRACTITIONER("practitioner"),
    OBSERVATION("observation"),
    CONCEPT_MAP("concept map"),
    ORGANIZATION("organization"),
    ENCOUNTER("encounter"),
    CONDITION("condition"),
    ALLERGY_INTOLERANCE("allergy intolerance"),
    PROCEDURE("procedure");

    private final String resourceString;
    
    ResourceTypeEnum(String resourceString) {
        this.resourceString = resourceString;
    }
}
