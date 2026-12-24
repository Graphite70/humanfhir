package com.humanfhir.R5.dtos.primitivetypes;

import java.util.regex.Pattern;


public record IdRecord (
    String id

) {
          private static final Pattern ID_PATTERN = Pattern.compile("[A-Za-z0-9\\-\\.]{1,64}");

    public IdRecord {
        if (id == null) id = "";
        if (!ID_PATTERN.matcher(id).matches()) throw new IllegalArgumentException("");        
    }
}