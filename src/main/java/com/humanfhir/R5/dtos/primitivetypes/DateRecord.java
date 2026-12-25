package com.humanfhir.R5.dtos.primitivetypes;

import java.util.regex.Pattern;


public record DateRecord (
    String date
) {
    private static final Pattern DATE_PATTERN = Pattern.compile("([0-9]([0-9]([0-9][1-9]|[1-9]0)|[1-9]00)|[1-9]000)(-(0[1-9]|1[0-2])(-(0[1-9]|[1-2][0-9]|3[0-1]))?)?");


    public DateRecord {
        if (date == null) {
            date = "";
        }
        if (!DATE_PATTERN.matcher(date).matches()) {
            throw new IllegalArgumentException("Invalid date.");
        }
    }

}