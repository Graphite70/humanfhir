package com.humanfhir.dtos;

import java.util.List;

public record HumanNameRecord(
        String code,
        String text,
        String family,
        List<String> given,
        List<String> prefix,
        List<String> suffix,
        PeriodRecord period
        ) {

    public HumanNameRecord {
        given = (given == null) ? List.of() : List.copyOf(given);
        prefix = (prefix == null) ? List.of() : List.copyOf(prefix);
        suffix = (suffix == null) ? List.of() : List.copyOf(suffix);
    }
}
