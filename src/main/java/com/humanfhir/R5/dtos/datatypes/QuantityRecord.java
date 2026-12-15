package com.humanfhir.R5.dtos.datatypes;

import com.humanfhir.R5.dtos.primitivetypes.CodeRecord;
import com.humanfhir.R5.dtos.primitivetypes.DecimalRecord;
import com.humanfhir.R5.dtos.primitivetypes.UriRecord;


public record QuantityRecord (
//   "value" : <decimal>, // Numerical value (with implicit precision)
//   "comparator" : "<code>", // < | <= | >= | > | ad - how to understand the value
//   "unit" : "<string>", // Unit representation
//   "system" : "<uri>", // I System that defines coded unit form
//   "code" : "<code>" // I Coded form of the unit
    DecimalRecord value,
    CodeRecord comparator,
    StringRecord unit,
    UriRecord system,
    CodeRecord code
) {
    
}