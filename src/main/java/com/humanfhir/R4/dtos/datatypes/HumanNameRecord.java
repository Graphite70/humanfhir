package com.humanfhir.R5.dtos.datatypes;

import java.util.List;

import com.humanfhir.R5.dtos.primitivetypes.CodeRecord;


public record HumanNameRecord (
//   "use" : "<code>", // usual | official | temp | nickname | anonymous | old | maiden
//   "text" : "<string>", // Text representation of the full name
//   "family" : "<string>", // Family name (often called 'Surname')
//   "given" : ["<string>"], // Given names (not always 'first'). Includes middle names
//   "prefix" : ["<string>"], // Parts that come before the name
//   "suffix" : ["<string>"], // Parts that come after the name
//   "period" : { Period } // Time period when name was/is in use
    CodeRecord use,
    StringRecord text,
    StringRecord family,
    List<StringRecord> given,
    List<StringRecord> prefix,
    List<StringRecord> suffix,
    PeriodRecord period
) {
    
}