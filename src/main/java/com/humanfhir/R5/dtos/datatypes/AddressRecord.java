package com.humanfhir.R5.dtos.datatypes;

import java.util.List;
import lombok.Builder;
import lombok.With;
import lombok.Singular;

import com.humanfhir.R5.dtos.primitivetypes.CodeRecord;


@With
@Builder(toBuilder=true)
public record AddressRecord (

    CodeRecord use,
    CodeRecord type,
    StringRecord text,
    @Singular("line") List<StringRecord> line,
    StringRecord city,
    StringRecord district,
    StringRecord state,
    StringRecord postalCode,
    StringRecord country,
    PeriodRecord period
) {
    public AddressRecord {
        line = (line == null) ? List.of() :List.copyOf(line);
    }
    
}