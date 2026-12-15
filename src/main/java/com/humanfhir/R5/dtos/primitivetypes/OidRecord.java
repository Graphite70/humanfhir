package com.humanfhir.R5.dtos.primitivetypes;

import java.util.regex.Pattern;


public record OidRecord (
    String oid
) {
    //https://www.hl7.org/fhir/datatypes.html#oid
    private static final Pattern OID_PATTERN = Pattern.compile("urn:oid:[0-2](\\.(0|[1-9][0-9]*))+");

    public OidRecord {
        //TBD
        if (oid == null) oid = "";
        if (!OID_PATTERN.matcher(oid).matches()) throw new IllegalArgumentException("");
    }
}