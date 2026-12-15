package com.humanfhir.R5.dtos.datatypes;

import com.humanfhir.R5.dtos.primitivetypes.CodeRecord;
import com.humanfhir.R5.dtos.primitivetypes.PositiveIntRecord;


public record ContactPointRecord (
//   "system" : "<code>", // I phone | fax | email | pager | url | sms | other
//   "value" : "<string>", // I The actual contact point details
//   "use" : "<code>", // home | work | temp | old | mobile - purpose of this contact point
//   "rank" : "<positiveInt>", // Specify preferred order of use (1 = highest)
//   "period" : { Period } // Time period when the contact point was/is in use
    CodeRecord system,
    StringRecord value,
    CodeRecord use,
    PositiveIntRecord rank,
    PeriodRecord period
) {
    
}