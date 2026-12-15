package com.humanfhir.R5.dtos.primitivetypes;

import java.util.regex.Pattern;


public record InstantRecord (
    String instant
) {
    private static final Pattern INSTANT_PATTERN = Pattern.compile("([0-9]([0-9]([0-9][1-9]|[1-9]0)|[1-9]00)|[1-9]000)-(0[1-9]|1[0-2])-(0[1-9]|[1-2][0-9]|3[0-1])T([01][0-9]|2[0-3]):[0-5][0-9]:([0-5][0-9]|60)(\\.[0-9]{1,9})?(Z|(\\+|-)((0[0-9]|1[0-3]):[0-5][0-9]|14:00))");

    public InstantRecord{
        if (instant == null) instant = "";
        if (!INSTANT_PATTERN.matcher(instant).matches()) throw new IllegalArgumentException("");

    }
}