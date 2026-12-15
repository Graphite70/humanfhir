package com.humanfhir.R5.dtos;

import java.time.LocalDateTime;
import java.util.List;

import com.humanfhir.R5.dtos.datatypes.ContactRecord;
import com.humanfhir.enums.GenderEnum;
import com.humanfhir.enums.MaritalStatusEnum;
import com.humanfhir.enums.ResourceTypeEnum;

public record PatientRecord (
    String identifier,
    Boolean active,
    String  name,
    GenderEnum gender,
    String birthDate,
    Boolean deceasedBoolean,
    LocalDateTime deceasedDateTime,
    String address,
    MaritalStatusEnum maritalStatus,
    Boolean multipleBirthBoolean,
    Integer multipleBirthInteger,
    Object photo,
    List<ContactRecord> contact




) implements Resource {

    public PatientRecord {

        contact = (contact == null) ? List.of() : List.copyOf(contact);

    }


    @Override
    public ResourceTypeEnum resourceType() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'resourceType'");
    }

//   "photo" : [{ Attachment }], // Image of the patient
//   "contact" : [{ // A contact party (e.g. guardian, partner, friend) for the patient
//     "relationship" : [{ CodeableConcept }], // The kind of relationship
//     "name" : { HumanName }, // I A name associated with the contact person
//     "telecom" : [{ ContactPoint }], // I A contact detail for the person
//     "address" : { Address }, // I Address for the contact person
//     "gender" : "<code>", // male | female | other | unknown
//     "organization" : { Reference(Organization) }, // I Organization that is associated with the contact
//     "period" : { Period } // The period during which this contact person or organization is valid to be contacted relating to this patient
//   }],
//   "communication" : [{ // A language which may be used to communicate with the patient about his or her health
//     "language" : { CodeableConcept }, // R!  The language which can be used to communicate with the patient about his or her health
//     "preferred" : <boolean> // Language preference indicator
//   }],
//   "generalPractitioner" : [{ Reference(Organization|Practitioner|
//    PractitionerRole) }], // Patient's nominated primary care provider
//   "managingOrganization" : { Reference(Organization) }, // Organization that is the custodian of the patient record
//   "link" : [{ // Link to a Patient or RelatedPerson resource that concerns the same actual individual
//     "other" : { Reference(Patient|RelatedPerson) }, // R!  The other patient or related person resource that the link refers to
//     "type" : "<code>" // R!  replaced-by | replaces | refer | seealso
//   }]
// }
}
