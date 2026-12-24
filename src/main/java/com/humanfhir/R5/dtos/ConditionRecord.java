package com.humanfhir.R5.dtos;

import java.util.List;

import com.humanfhir.R5.dtos.datatypes.AgeRecord;
import com.humanfhir.R5.dtos.datatypes.AnnotationRecord;
import com.humanfhir.R5.dtos.datatypes.CodeableConceptRecord;
import com.humanfhir.R5.dtos.datatypes.CodeableReferenceRecord;
import com.humanfhir.R5.dtos.datatypes.IdentifierRecord;
import com.humanfhir.R5.dtos.datatypes.PeriodRecord;
import com.humanfhir.R5.dtos.datatypes.RangeRecord;
import com.humanfhir.R5.dtos.datatypes.ReferenceRecord;
import com.humanfhir.R5.dtos.primitivetypes.DateTimeRecord;
import com.humanfhir.R5.dtos.primitivetypes.StringRecord;
import com.humanfhir.enums.ResourceTypeEnum;

import lombok.Builder;
import lombok.Singular;
import lombok.With;


@With
@Builder(toBuilder =  true)
public record ConditionRecord (
    IdentifierRecord identifier,
    CodeableConceptRecord clinicalStatus,
    CodeableConceptRecord verificationStatus,
    @Singular("category") List<CodeableConceptRecord> category,
    CodeableConceptRecord severity,
    CodeableConceptRecord code,
    @Singular("bodySite") List<CodeableConceptRecord> bodySite,
    ReferenceRecord subject,
    ReferenceRecord encounter,
    DateTimeRecord onsetDateTime,
    AgeRecord onsetAge,
    PeriodRecord onsetPeriod,
    RangeRecord onsetRange,
    StringRecord onsetString,
    DateTimeRecord abatementDateTime,
    AgeRecord abatementAge,
    PeriodRecord abatementPeriod,
    RangeRecord abatementRange,
    StringRecord abatementString,
    DateTimeRecord recordedDate,
    List<ConditionParticipantRecord> participant,
    List<ConditionStageRecord> stage,
    List<CodeableReferenceRecord> evidence,
    AnnotationRecord note
) implements ResourceInterface {
    
    @Override
    public ResourceTypeEnum resourceType() {
        return ResourceTypeEnum.CONDITION;
    }

    public record ConditionParticipantRecord (

        List<CodeableConceptRecord> type,
        ReferenceRecord actor
    ) {

    }

    public record ConditionStageRecord (

        CodeableConceptRecord summary,
        List<ReferenceRecord> assessment,
        CodeableConceptRecord type
    ) {

    }
}