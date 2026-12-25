package com.humanfhir.R5.dtos.primitivetypes;

import java.util.regex.Pattern;

public record UuidRecord(
        String uuid
        ) {

    private static final Pattern UUID_PATTERN = Pattern.compile("urn:uuid:[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}");

    public UuidRecord {
        if (uuid == null) {
            uuid = "";
        }
        if (!UUID_PATTERN.matcher(uuid).matches()) {
            throw new IllegalArgumentException("Invalid Uuid.");
        }
    }
}
