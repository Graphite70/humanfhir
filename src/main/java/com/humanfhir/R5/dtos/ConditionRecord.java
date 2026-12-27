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
@Builder(toBuilder = true)
public record ConditionRecord(
        IdentifierRecord identifier,
        CodeableConceptRecord clinicalStatus,
        CodeableConceptRecord verificationStatus,
        @Singular("category")
        List<CodeableConceptRecord> category,
        CodeableConceptRecord severity,
        CodeableConceptRecord code,
        @Singular("bodySite")
        List<CodeableConceptRecord> bodySite,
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
        @Singular("participant")
        List<ConditionParticipantRecord> participant,
        @Singular("stage")
        List<ConditionStageRecord> stage,
        @Singular("evidence")
        List<CodeableReferenceRecord> evidence,
        AnnotationRecord note
        ) implements ResourceInterface {

    public ConditionRecord {
        category = (category == null) ? List.of() : List.copyOf(category);
        bodySite = (bodySite == null) ? List.of() : List.copyOf(bodySite);
        participant = (participant == null) ? List.of() : List.copyOf(participant);
        stage = (stage == null) ? List.of() : List.copyOf(stage);
        evidence = (evidence == null) ? List.of() : List.copyOf(evidence);
    }

    @Override
    public ResourceTypeEnum resourceType() {
        return ResourceTypeEnum.CONDITION;
    }

    @With
    @Builder(toBuilder = true)
    public record ConditionParticipantRecord(
            List<CodeableConceptRecord> type,
            ReferenceRecord actor
            ) {

        public ConditionParticipantRecord {
            type = (type == null) ? List.of() : List.copyOf(type);
        }
    }

    @With
    @Builder(toBuilder = true)
    public record ConditionStageRecord(
            CodeableConceptRecord summary,
            List<ReferenceRecord> assessment,
            CodeableConceptRecord type
            ) {

        public ConditionStageRecord {
            assessment = (assessment == null) ? List.of() : List.copyOf(assessment);
        }
    }
}
