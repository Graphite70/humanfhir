package com.humanfhir.R5.dtos.primitivetypes;

import java.util.regex.Pattern;



public record CodeRecord (
    String code

) {
    //https://www.hl7.org/fhir/datatypes.html#code
    private static final Pattern CODE_PATTERN = Pattern.compile("[^\\s]+( [^\\s]+)*");

    public CodeRecord{
        if (code == null) code = "";

        if (!CODE_PATTERN.matcher(code).matches()) throw new IllegalArgumentException("Code needs to be a string which has at least one character and no leading or trailing whitespace, and where there is no whitespace other than single spaces in the contents.");

    }
}