package com.humanfhir.R5.dtos.datatypes;

import com.humanfhir.R5.dtos.primitivetypes.CodeRecord;
import com.humanfhir.R5.dtos.primitivetypes.UriRecord;

public record IdentifierRecord (
//   // from Element: extension
//   "use" : "<code>", // usual | official | temp | secondary | old (If known)
//   "type" : { CodeableConcept }, // Description of identifier
//   "system" : "<uri>", // The namespace for the identifier value
//   "value" : "<string>", // I The value that is unique
//   "period" : { Period }, // Time period when id is/was valid for use
//   "assigner" : { Reference(Organization) } // Organization that issued id (may be just text)
    CodeRecord use,
    CodeableConceptRecord type,
    UriRecord system,
    StringRecord value,
    PeriodRecord period,
    ReferenceRecord assigner
    

) {


}