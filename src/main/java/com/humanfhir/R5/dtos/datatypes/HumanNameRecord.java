package com.humanfhir.R5.dtos.datatypes;

import java.util.List;
import lombok.Builder;
import lombok.Singular;
import lombok.With;

import com.humanfhir.R5.dtos.primitivetypes.CodeRecord;

@With
@Builder(toBuilder=true)
public record HumanNameRecord(
        CodeRecord use,
        StringRecord text,
        StringRecord family,
        @Singular("given") List<StringRecord> given,
        @Singular("prefix") List<StringRecord> prefix,
        @Singular("suffix") List<StringRecord> suffix,
        PeriodRecord period
        ) {

    public HumanNameRecord {
        given = (given == null) ? List.of() : List.copyOf(given);
        prefix = (prefix == null) ? List.of() : List.copyOf(prefix);
        suffix = (suffix == null) ? List.of() : List.copyOf(suffix);

    }
}
