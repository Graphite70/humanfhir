package com.humanfhir.R5.dtos.primitivetypes;

import java.util.regex.Pattern;


public record TimeRecord (
    String time

) {
    private static final Pattern TIME_PATTERN = Pattern.compile("([01][0-9]|2[0-3]):[0-5][0-9]:([0-5][0-9]|60)(\\.[0-9]{1,9})?");

    public TimeRecord {
        if (time == null) time = "";
        if (!TIME_PATTERN.matcher(time).matches()) throw new IllegalArgumentException("");
    }
}