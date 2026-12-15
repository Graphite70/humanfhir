package com.humanfhir.R5.dtos.datatypes;

public record CodeableConceptRecord (
//   "coding" : [{ Coding }], // Code defined by a terminology system
//   "text" : "<string>" // Plain text representation of the concept
    CodingRecord coding,
    StringRecord tex

) {
    
}