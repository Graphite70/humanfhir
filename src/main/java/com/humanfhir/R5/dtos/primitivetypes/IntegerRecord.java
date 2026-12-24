package com.humanfhir.R5.dtos.primitivetypes;

public record IntegerRecord(
        String integer
        ) {

    public int intValue() {
        return Integer.parseInt(integer);
    }
}
