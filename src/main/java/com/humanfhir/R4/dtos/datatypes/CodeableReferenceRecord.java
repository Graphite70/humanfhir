package com.humanfhir.R5.dtos.datatypes;



public record CodeableReferenceRecord (
// {doco
//   // from Element: extension
//   "concept" : { CodeableConcept }, // Reference to a concept (by class)
//   "reference" : { Reference } // Reference to a resource (by instance)
// }
    CodeableConceptRecord concept,
    ReferenceRecord reference

) {

}