package com.humanfhir.R5.dtos.primitivetypes;

import java.util.regex.Pattern;


public record UnsignedIntRecord (
    String unsignedInt
) {
        private static final Pattern UNSIGNED_INT_PATTERN = Pattern.compile("[1-9][0-9]*");


    public UnsignedIntRecord {
                if (Integer.parseInt(unsignedInt) < 0) {
            throw new IllegalArgumentException("UnsignedInt needs to be a positive integer or zero.");
        }

        if (unsignedInt == null) {
            unsignedInt = "";
        }
        if (!UNSIGNED_INT_PATTERN.matcher(unsignedInt).matches()) {
            throw new IllegalArgumentException("Invalid UnsignedInt.");
        }
    }
}