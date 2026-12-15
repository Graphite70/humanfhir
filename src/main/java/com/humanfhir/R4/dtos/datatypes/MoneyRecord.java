package com.humanfhir.R5.dtos.datatypes;

import com.humanfhir.R5.dtos.primitivetypes.CodeRecord;
import com.humanfhir.R5.dtos.primitivetypes.DecimalRecord;


public record MoneyRecord (
    DecimalRecord value,
    CodeRecord currency
) {


}