package com.humanfhir.R5.dtos.primitivetypes;

public record PositiveIntRecord (int value) {

    public PositiveIntRecord {
        if (value <= 0) {
            throw new IllegalArgumentException("Value needs to be a positive integer.");
        }
    }

}