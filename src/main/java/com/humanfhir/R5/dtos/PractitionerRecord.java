package com.humanfhir.R5.dtos;

import java.util.List;

import com.humanfhir.R5.dtos.datatypes.AddressRecord;
import com.humanfhir.R5.dtos.datatypes.AttachmentRecord;
import com.humanfhir.R5.dtos.datatypes.CodeableConceptRecord;
import com.humanfhir.R5.dtos.datatypes.ContactPointRecord;
import com.humanfhir.R5.dtos.datatypes.HumanNameRecord;
import com.humanfhir.R5.dtos.datatypes.IdentifierRecord;
import com.humanfhir.R5.dtos.datatypes.PeriodRecord;
import com.humanfhir.R5.dtos.datatypes.ReferenceRecord;
import com.humanfhir.R5.dtos.primitivetypes.CodeRecord;
import com.humanfhir.R5.dtos.primitivetypes.DateRecord;
import com.humanfhir.R5.dtos.primitivetypes.DateTimeRecord;
import com.humanfhir.enums.ResourceTypeEnum;


public record PractitionerRecord (
// {doco
//   "resourceType" : "Practitioner",
//   // from Resource: id, meta, implicitRules, and language
//   // from DomainResource: text, contained, extension, and modifierExtension
//   "identifier" : [{ Identifier }], // An identifier for the person as this agent
//   "active" : <boolean>, // Whether this practitioner's record is in active use
//   "name" : [{ HumanName }], // The name(s) associated with the practitioner
//   "telecom" : [{ ContactPoint }], // A contact detail for the practitioner (that apply to all roles)
//   "gender" : "<code>", // male | female | other | unknown
//   "birthDate" : "<date>", // The date  on which the practitioner was born
//   // deceased[x]: Indicates if the practitioner is deceased or not. One of these 2:
//   "deceasedBoolean" : <boolean>,
//   "deceasedDateTime" : "<dateTime>",
//   "address" : [{ Address }], // Address(es) of the practitioner that are not role specific (typically home address)
//   "photo" : [{ Attachment }], // Image of the person
//   "qualification" : [{ // Qualifications, certifications, accreditations, licenses, training, etc. pertaining to the provision of care
//     "identifier" : [{ Identifier }], // An identifier for this qualification for the practitioner
//     "code" : { CodeableConcept }, // R!  Coded representation of the qualification icon
//     "period" : { Period }, // Period during which the qualification is valid
//     "issuer" : { Reference(Organization) } // Organization that regulates and issues the qualification
//   }],
//   "communication" : [{ // A language which may be used to communicate with the practitioner
//     "language" : { CodeableConcept }, // R!  The language code used to communicate with the practitioner
//     "preferred" : <boolean> // Language preference indicator
//   }]
// }
        IdentifierRecord identifier,
        Boolean active,
        HumanNameRecord name,
        List<ContactPointRecord> telecom,
        CodeRecord gender,
        DateRecord birthDate,
        Boolean deceasedBoolean,
        DateTimeRecord deceasedDateTime,
        List<AddressRecord> address,
        List<AttachmentRecord> photo,
        List<PractitionerQualificationRecord> qualification,
        List<PractitionerCommunicationRecord> communication
        


        
) implements ResourceInterface {

    @Override
    public ResourceTypeEnum resourceType() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public record PractitionerQualificationRecord (

        List<IdentifierRecord> identifier,
        CodeableConceptRecord code,
        PeriodRecord period,
        ReferenceRecord issuer
    ) {

    }

    public record PractitionerCommunicationRecord (
//   "communication" : [{ // A language which may be used to communicate with the practitioner
//     "language" : { CodeableConcept }, // R!  The language code used to communicate with the practitioner
//     "preferred" : <boolean> // Language preference indicator
//   }]
        CodeableConceptRecord language,
        Boolean preferred

    ) {

    }

}