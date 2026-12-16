package com.humanfhir.R5.dtos;

import java.util.List;

import com.humanfhir.R5.dtos.datatypes.CodeableConceptRecord;
import com.humanfhir.R5.dtos.datatypes.CodingRecord;
import com.humanfhir.R5.dtos.datatypes.IdentifierRecord;
import com.humanfhir.R5.dtos.datatypes.PeriodRecord;
import com.humanfhir.R5.dtos.metadatatypes.ContactDetailRecord;
import com.humanfhir.R5.dtos.metadatatypes.UsageContextRecord;
import com.humanfhir.R5.dtos.primitivetypes.CodeRecord;
import com.humanfhir.R5.dtos.primitivetypes.DateRecord;
import com.humanfhir.R5.dtos.primitivetypes.DateTimeRecord;
import com.humanfhir.R5.dtos.primitivetypes.MarkdownRecord;
import com.humanfhir.R5.dtos.primitivetypes.StringRecord;
import com.humanfhir.R5.dtos.primitivetypes.UriRecord;
import com.humanfhir.enums.ResourceTypeEnum;


public record ConceptMapRecord (
// {doco
//   "resourceType" : "ConceptMap",
//   // from Resource: id, meta, implicitRules, and language
//   // from DomainResource: text, contained, extension, and modifierExtension
//   "url" : "<uri>", // Canonical identifier for this concept map, represented as a URI (globally unique)
    UriRecord url,
//   "identifier" : [{ Identifier }], // Additional identifier for the concept map
    List<IdentifierRecord> identifier,
//   "version" : "<string>", // Business version of the concept map
    StringRecord version,
//   // versionAlgorithm[x]: How to compare versions. One of these 2:
//   "versionAlgorithmString" : "<string>",
    StringRecord versionAlgorithmString,
//   "versionAlgorithmCoding" : { Coding },
    CodingRecord versionAlgorithmCoding,
//   "name" : "<string>", // I Name for this concept map (computer friendly)
    StringRecord name,
//   "title" : "<string>", // Name for this concept map (human friendly)
    StringRecord title,
//   "status" : "<code>", // I R!  draft | active | retired | unknown
    CodeRecord status,
//   "experimental" : <boolean>, // For testing purposes, not real usage
    Boolean experimental,
//   "date" : "<dateTime>", // Date last changed
    DateTimeRecord date,
//   "publisher" : "<string>", // Name of the publisher/steward (organization or individual)
    StringRecord publisher,
//   "contact" : [{ ContactDetail }], // Contact details for the publisher
    List<ContactDetailRecord> contact,
//   "description" : "<markdown>", // Natural language description of the concept map
    MarkdownRecord description,
//   "useContext" : [{ UsageContext }], // The context that the content is intended to support
    List<UsageContextRecord> useContext,
//   "jurisdiction" : [{ CodeableConcept }], // Intended jurisdiction for concept map (if applicable)
    List<CodeableConceptRecord> jurisdiction,
//   "purpose" : "<markdown>", // Why this concept map is defined
    MarkdownRecord purpose,
//   "copyright" : "<markdown>", // Use and/or publishing restrictions
    MarkdownRecord copyright,
//   "copyrightLabel" : "<string>", // Copyright holder and year(s)
    StringRecord copyrightLabel,
//   "approvalDate" : "<date>", // When the ConceptMap was approved by publisher
    DateRecord approvalDate,
//   "lastReviewDate" : "<date>", // When the ConceptMap was last reviewed by the publisher
    DateRecord lastReviewData,
//   "effectivePeriod" : { Period }, // When the ConceptMap is expected to be used
    PeriodRecord effectivePeriod,
//   "topic" : [{ CodeableConcept }], // E.g. Education, Treatment, Assessment, etc
    List<CodeableConceptRecord> topic,
//   "author" : [{ ContactDetail }], // Who authored the ConceptMap
    List<ContactDetailRecord> author
//   "editor" : [{ ContactDetail }], // Who edited the ConceptMap
//   "reviewer" : [{ ContactDetail }], // Who reviewed the ConceptMap
//   "endorser" : [{ ContactDetail }], // Who endorsed the ConceptMap
//   "relatedArtifact" : [{ RelatedArtifact }], // Additional documentation, citations, etc
//   "property" : [{ // Additional properties of the mapping
//     "code" : "<code>", // R!  Identifies the property on the mappings, and when referred to in the $translate operation
//     "uri" : "<uri>", // Formal identifier for the property
//     "description" : "<string>", // Why the property is defined, and/or what it conveys
//     "type" : "<code>", // I R!  Coding | string | integer | boolean | dateTime | decimal | code
//     "system" : "<canonical(CodeSystem)>" // I The CodeSystem from which code values come
//   }],
//   "additionalAttribute" : [{ // Definition of an additional attribute to act as a data source or target
//     "code" : "<code>", // R!  Identifies this additional attribute through this resource
//     "uri" : "<uri>", // Formal identifier for the data element referred to in this attribte
//     "description" : "<string>", // Why the additional attribute is defined, and/or what the data element it refers to is
//     "type" : "<code>" // R!  code | Coding | string | boolean | Quantity
//   }],
//   // sourceScope[x]: The source value set that contains the concepts that are being mapped. One of these 2:
//   "sourceScopeUri" : "<uri>",
//   "sourceScopeCanonical" : "<canonical(ValueSet)>",
//   // targetScope[x]: The target value set which provides context for the mappings. One of these 2:
//   "targetScopeUri" : "<uri>",
//   "targetScopeCanonical" : "<canonical(ValueSet)>",
//   "group" : [{ // Same source and target systems
//     "source" : "<canonical(CodeSystem)>", // Source system where concepts to be mapped are defined
//     "target" : "<canonical(CodeSystem)>", // Target system that the concepts are to be mapped to
//     "element" : [{ // R!  Mappings for a concept from the source set
//       "code" : "<code>", // I Identifies element being mapped
//       "display" : "<string>", // Display for the code
//       "valueSet" : "<canonical(ValueSet)>", // I Identifies the set of concepts being mapped
//       "noMap" : <boolean>, // I No mapping to a target concept for this source concept
//       "target" : [{ // I Concept in target system for element
//         "code" : "<code>", // I Code that identifies the target element
//         "display" : "<string>", // Display for the code
//         "valueSet" : "<canonical(ValueSet)>", // I Identifies the set of target concepts
//         "relationship" : "<code>", // I R!  related-to | equivalent | source-is-narrower-than-target | source-is-broader-than-target | not-related-to
//         "comment" : "<string>", // I Description of status/issues in mapping
//         "property" : [{ // Property value for the source -> target mapping
//           "code" : "<code>", // R!  Reference to ConceptMap.property.code
//           // value[x]: Value of the property for this concept. One of these 7:
//           "valueCoding" : { Coding },
//           "valueString" : "<string>",
//           "valueInteger" : <integer>,
//           "valueBoolean" : <boolean>,
//           "valueDateTime" : "<dateTime>",
//           "valueDecimal" : <decimal>,
//           "valueCode" : "<code>"
//         }],
//         "dependsOn" : [{ // Other properties required for this mapping
//           "attribute" : "<code>", // R!  A reference to a mapping attribute defined in ConceptMap.additionalAttribute
//           // value[x]: Value of the referenced data element. One of these 5:
//           "valueCode" : "<code>",
//           "valueCoding" : { Coding },
//           "valueString" : "<string>",
//           "valueBoolean" : <boolean>,
//           "valueQuantity" : { Quantity },
//           "valueSet" : "<canonical(ValueSet)>" // I The mapping depends on a data element with a value from this value set
//         }],
//         "product" : [{ Content as for ConceptMap.group.element.target.dependsOn }] // Other data elements that this mapping also produces
//       }]
//     }],
//     "unmapped" : { // What to do when there is no mapping target for the source concept and ConceptMap.group.element.noMap is not true
//       "mode" : "<code>", // I R!  use-source-code | fixed | other-map
//       "code" : "<code>", // I Fixed code when mode = fixed
//       "display" : "<string>", // I Display for the code
//       "valueSet" : "<canonical(ValueSet)>", // I Fixed code set when mode = fixed
//       "relationship" : "<code>", // I related-to | equivalent | source-is-narrower-than-target | source-is-broader-than-target | not-related-to
//       "otherMap" : "<canonical(ConceptMap)>" // I canonical reference to an additional ConceptMap to use for mapping if the source concept is unmapped
//     }
//   }]
// }

) implements ResourceInterface {

    @Override
    public ResourceTypeEnum resourceType() {
        throw new UnsupportedOperationException("Not supported yet.");
    }



}