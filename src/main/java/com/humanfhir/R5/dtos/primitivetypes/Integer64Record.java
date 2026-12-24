package com.humanfhir.R5.dtos.primitivetypes;

import java.util.regex.Pattern;

public record Integer64Record(
        String integer64
        ) {
            private static final Pattern INTEGER_64_PATTERN = Pattern.compile("(?:[A-Za-z0-9+/]{4})*(?:[A-Za-z0-9+/]{2}==|[A-Za-z0-9+/]{3}=)?");

    public Integer64Record {
        if(integer64 == null) integer64 = "";
        if (!INTEGER_64_PATTERN.matcher(integer64).matches()) throw new IllegalArgumentException("");
    }

    public int intValue() {
        return Integer.parseInt(integer64);
    }

}
