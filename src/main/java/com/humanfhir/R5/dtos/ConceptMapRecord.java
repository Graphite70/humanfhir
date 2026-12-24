package com.humanfhir.R5.dtos;

import java.util.List;

import lombok.Builder;
import lombok.With;
import lombok.Singular;

import com.humanfhir.R5.dtos.datatypes.CodeableConceptRecord;
import com.humanfhir.R5.dtos.datatypes.CodingRecord;
import com.humanfhir.R5.dtos.datatypes.IdentifierRecord;
import com.humanfhir.R5.dtos.datatypes.PeriodRecord;
import com.humanfhir.R5.dtos.metadatatypes.ContactDetailRecord;
import com.humanfhir.R5.dtos.metadatatypes.UsageContextRecord;
import com.humanfhir.R5.dtos.primitivetypes.CanonicalRecord;
import com.humanfhir.R5.dtos.primitivetypes.CodeRecord;
import com.humanfhir.R5.dtos.primitivetypes.DateRecord;
import com.humanfhir.R5.dtos.primitivetypes.DateTimeRecord;
import com.humanfhir.R5.dtos.primitivetypes.MarkdownRecord;
import com.humanfhir.R5.dtos.primitivetypes.StringRecord;
import com.humanfhir.R5.dtos.primitivetypes.UriRecord;
import com.humanfhir.enums.ResourceTypeEnum;

@With
@Builder(toBuilder = true)
public record ConceptMapRecord(
        UriRecord url,
        @Singular("identifier")
        List<IdentifierRecord> identifier,
        StringRecord version,
        StringRecord versionAlgorithmString,
        CodingRecord versionAlgorithmCoding,
        StringRecord name,
        StringRecord title,
        CodeRecord status,
        Boolean experimental,
        DateTimeRecord date,
        StringRecord publisher,
        @Singular("contact")
        List<ContactDetailRecord> contact,
        MarkdownRecord description,
        @Singular("useContext")
        List<UsageContextRecord> useContext,
        @Singular("jurisdiction")
        List<CodeableConceptRecord> jurisdiction,
        MarkdownRecord purpose,
        MarkdownRecord copyright,
        StringRecord copyrightLabel,
        DateRecord approvalDate,
        DateRecord lastReviewData,
        PeriodRecord effectivePeriod,
        @Singular("topic")
        List<CodeableConceptRecord> topic,
        @Singular("author")
        List<ContactDetailRecord> author,
        @Singular("property")
        List<PractitionerPropertyRecord> property,
        @Singular("additionalAttribute")
        List<PractitionerAdditionalAttributeRecord> additionalAttribute,
        UriRecord sourceScopeUri,
        CanonicalRecord sourceScopeCanonical,
        UriRecord targetScopeUri,
        CanonicalRecord targetScopeCanonical,
        PractitionerGroupRecord group
        ) implements ResourceInterface {

    public ConceptMapRecord {
        identifier = (identifier == null) ? List.of() : List.copyOf(identifier);
        contact = (contact == null) ? List.of() : List.copyOf(contact);
        useContext = (useContext == null) ? List.of() : List.copyOf(useContext);
        jurisdiction = (jurisdiction == null) ? List.of() : List.copyOf(jurisdiction);
        topic = (topic == null) ? List.of() : List.copyOf(topic);
        author = (author == null) ? List.of() : List.copyOf(author);
        property = (property == null) ? List.of() : List.copyOf(property);
        additionalAttribute = (additionalAttribute == null) ? List.of() : List.copyOf(additionalAttribute);

    }

    @Override
    public ResourceTypeEnum resourceType() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @With
    @Builder(toBuilder = true)
    public record PractitionerPropertyRecord(
            CodeRecord code,
            UriRecord uri,
            StringRecord description,
            CodeRecord type,
            CanonicalRecord system
            ) {

    }

    @With
    @Builder(toBuilder = true)
    public record PractitionerAdditionalAttributeRecord(
            CodeRecord code,
            UriRecord uri,
            StringRecord description,
            CodeRecord type
            ) {

    }

    @With
    @Builder(toBuilder = true)
    public record PractitionerGroupRecord(
            CanonicalRecord source,
            CanonicalRecord target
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
            ) {

        @With
        @Builder(toBuilder = true)
        public record PratitionerGroupElementRecord(
                //     "element" : [{ // R!  Mappings for a concept from the source set
                //       "code" : "<code>", // I Identifies element being mapped
                CodeRecord code,
                //       "display" : "<string>", // Display for the code
                StringRecord display,
                //       "valueSet" : "<canonical(ValueSet)>", // I Identifies the set of concepts being mapped
                CanonicalRecord valueSet,
                //       "noMap" : <boolean>, // I No mapping to a target concept for this source concept
                Boolean noMap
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
                ) {

            @With
            @Builder(toBuilder = true)
            public record PractitionerGroupElementTargetRecord() {

                public record PractitionerGroupElementTargetPropertyRecord() {

                }

                public record PractitionerGroupElementTargetDependsOnRecord() {

                }
            }
        }

        @With
        @Builder(toBuilder = true)
        public record PractitionerGroupUnmappedRecord(
                CodeRecord mode,
                CodeRecord code,
                StringRecord display,
                CanonicalRecord valueSet,
                CodeRecord relationship,
                CanonicalRecord othermap
                ) {

        }
    }
}
