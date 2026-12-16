package com.humanfhir.R5.dtos.metadatatypes;

import java.util.List;

import com.humanfhir.R5.dtos.datatypes.ContactPointRecord;
import com.humanfhir.R5.dtos.primitivetypes.StringRecord;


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