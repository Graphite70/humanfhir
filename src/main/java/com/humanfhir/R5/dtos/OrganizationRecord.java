package com.humanfhir.R5.dtos;

import java.util.List;

import com.humanfhir.R5.dtos.datatypes.CodeableConceptRecord;
import com.humanfhir.R5.dtos.datatypes.IdentifierRecord;
import com.humanfhir.R5.dtos.datatypes.PeriodRecord;
import com.humanfhir.R5.dtos.datatypes.ReferenceRecord;
import com.humanfhir.R5.dtos.metadatatypes.ExtendedContactDetailRecord;
import com.humanfhir.R5.dtos.primitivetypes.MarkdownRecord;
import com.humanfhir.R5.dtos.primitivetypes.StringRecord;
import com.humanfhir.enums.ResourceTypeEnum;

import lombok.Builder;
import lombok.With;
import lombok.Singular;

@With
@Builder(toBuilder = true)
public record OrganizationRecord(
        IdentifierRecord identifier,
        Boolean active,
        @Singular("type")
        List<CodeableConceptRecord> type,
        StringRecord name,
        @Singular("alias")
        List<StringRecord> alias,
        MarkdownRecord description,
        @Singular("contact")
        List<ExtendedContactDetailRecord> contact,
        ReferenceRecord partOf,
        @Singular("endpoint")
        List<ReferenceRecord> endpoint,
        @Singular("qualification")
        List<OrganizationQualificationRecord> qualification
        ) implements ResourceInterface {

    public OrganizationRecord {
        type = (type == null) ? List.of() : List.copyOf(type);
        alias = (alias == null) ? List.of() : List.copyOf(alias);
        contact = (contact == null) ? List.of() : List.copyOf(contact);
        endpoint = (endpoint == null) ? List.of() : List.copyOf(endpoint);
        qualification = (qualification == null) ? List.of() : List.copyOf(qualification);
    }

    @Override
    public ResourceTypeEnum resourceType() {
        return ResourceTypeEnum.ORGANIZATION;
    }

    @With
    @Builder(toBuilder = true)
    public record OrganizationQualificationRecord(
            IdentifierRecord identifier,
            CodeableConceptRecord code,
            PeriodRecord period,
            ReferenceRecord issuer
            ) {

    }
}
