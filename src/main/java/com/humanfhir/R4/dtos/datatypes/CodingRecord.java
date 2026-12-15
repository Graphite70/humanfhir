package com.humanfhir.R5.dtos.datatypes;

import com.humanfhir.R5.dtos.primitivetypes.CodeRecord;
import com.humanfhir.R5.dtos.primitivetypes.UriRecord;


public record CodingRecord (
//   "system" : "<uri>", // Identity of the terminology system
//   "version" : "<string>", // Version of the system - if relevant
//   "code" : "<code>", // I Symbol in syntax defined by the system
//   "display" : "<string>", // I Representation defined by the system
//   "userSelected" : <boolean> // If this coding was chosen directly by the user
    UriRecord system,
    StringRecord version,
    CodeRecord code,
    StringRecord display
    
) {
    
}