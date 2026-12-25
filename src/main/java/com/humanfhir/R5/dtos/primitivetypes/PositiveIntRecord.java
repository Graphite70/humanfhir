package com.humanfhir.R5.dtos.primitivetypes;

import java.util.regex.Pattern;

public record PositiveIntRecord(
        String positiveInt
        ) {

    private static final Pattern POSITIVE_INT_PATTERN = Pattern.compile("[1-9][0-9]*");

    public PositiveIntRecord {

        if (Integer.parseInt(positiveInt) <= 0) {
            throw new IllegalArgumentException("PositiveInt needs to be a positive integer.");
        }

        if (positiveInt == null) {
            positiveInt = "";
        }
        if (!POSITIVE_INT_PATTERN.matcher(positiveInt).matches()) {
            throw new IllegalArgumentException("Invalid PositiveInt.");
        }
    }

    public int intValue() {
        return Integer.parseInt(positiveInt);
    }

}
