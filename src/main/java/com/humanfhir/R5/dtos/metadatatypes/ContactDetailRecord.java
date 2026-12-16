package com.humanfhir.R5.dtos.metadatatypes;


public record ContactDetailRecord (
// {doco
//   // from Element: extension
//   "name" : "<string>", // Name of an individual to contact
//   "telecom" : [{ ContactPoint }] // Contact details for individual or organization
// }
    StringRecord name,
    List<ContactPointRecord> telecom
) {

}