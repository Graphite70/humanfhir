package com.humanfhir.R5.dtos;

import com.humanfhir.R5.dtos.datatypes.CodeableConceptRecord;
import com.humanfhir.R5.dtos.datatypes.IdentifierRecord;
import com.humanfhir.R5.dtos.datatypes.PeriodRecord;
import com.humanfhir.R5.dtos.datatypes.ReferenceRecord;
import com.humanfhir.enums.ResourceTypeEnum;

import lombok.Builder;
import lombok.With;
import lombok.Singular;


public record OrganizationRecord (
// {doco
//   "resourceType" : "Organization",
//   // from Resource: id, meta, implicitRules, and language
//   // from DomainResource: text, contained, extension, and modifierExtension
//   "identifier" : [{ Identifier }], // I Identifies this organization  across multiple systems
//   "active" : <boolean>, // Whether the organization's record is still in active use
//   "type" : [{ CodeableConcept }], // Kind of organization
//   "name" : "<string>", // I Name used for the organization
//   "alias" : ["<string>"], // A list of alternate names that the organization is known as, or was known as in the past
//   "description" : "<markdown>", // Additional details about the Organization that could be displayed as further information to identify the Organization beyond its name
//   "contact" : [{ ExtendedContactDetail }], // Official contact details for the Organization
//   "partOf" : { Reference(Organization) }, // The organization of which this organization forms a part
//   "endpoint" : [{ Reference(Endpoint) }], // Technical endpoints providing access to services operated for the organization
//   "qualification" : [{ // Qualifications, certifications, accreditations, licenses, training, etc. pertaining to the provision of care
//     "identifier" : [{ Identifier }], // An identifier for this qualification for the organization
//     "code" : { CodeableConcept }, // R!  Coded representation of the qualification
//     "period" : { Period }, // Period during which the qualification is valid
//     "issuer" : { Reference(Organization) } // Organization that regulates and issues the qualification
//   }]
// }
) implements ResourceInterface {
    @Override
    public ResourceTypeEnum resourceType() {
        return ResourceTypeEnum.ORGANIZATION;
    }

    public record OrganizationQualificationRecord (
//   "qualification" : [{ // Qualifications, certifications, accreditations, licenses, training, etc. pertaining to the provision of care
//     "identifier" : [{ Identifier }], // An identifier for this qualification for the organization
//     "code" : { CodeableConcept }, // R!  Coded representation of the qualification
//     "period" : { Period }, // Period during which the qualification is valid
//     "issuer" : { Reference(Organization) } // Organization that regulates and issues the qualification
//   }]
        IdentifierRecord identifier,
        CodeableConceptRecord code,
        PeriodRecord period,
        ReferenceRecord issuer
    ) {

    }
}