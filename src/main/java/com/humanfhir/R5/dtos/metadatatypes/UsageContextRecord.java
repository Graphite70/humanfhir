package com.humanfhir.R5.dtos.metadatatypes;

import com.humanfhir.R5.dtos.datatypes.CodeableConceptRecord;
import com.humanfhir.R5.dtos.datatypes.CodingRecord;
import com.humanfhir.R5.dtos.datatypes.QuantityRecord;
import com.humanfhir.R5.dtos.datatypes.RangeRecord;
import com.humanfhir.R5.dtos.datatypes.ReferenceRecord;


public record UsageContextRecord (

    CodingRecord code,
    CodeableConceptRecord valueCodeableConcept,
    QuantityRecord valueQuantity,
    RangeRecord valueRange,
    ReferenceRecord valzueReference
) {

}