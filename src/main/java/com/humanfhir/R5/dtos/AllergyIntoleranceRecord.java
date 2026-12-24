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
import com.humanfhir.R5.dtos.primitivetypes.CodeRecord;
import com.humanfhir.R5.dtos.primitivetypes.DateTimeRecord;
import com.humanfhir.R5.dtos.primitivetypes.StringRecord;
import com.humanfhir.enums.ResourceTypeEnum;

import lombok.Builder;
import lombok.Singular;
import lombok.With;

@With
@Builder(toBuilder = true)
public record AllergyIntoleranceRecord(
        @Singular("identifier")
        List<IdentifierRecord> identifier,
        CodeableConceptRecord clinicalStatus,
        CodeableConceptRecord verificationStatus,
        CodeableConceptRecord type,
        @Singular("category")
        List<CodeRecord> category,
        CodeRecord criticality,
        CodeableConceptRecord code,
        ReferenceRecord patient,
        ReferenceRecord encounter,
        DateTimeRecord onsetDateTime,
        AgeRecord onsetAge,
        PeriodRecord onsetPeriod,
        RangeRecord onsetRange,
        StringRecord onsetString,
        DateTimeRecord recordedDate,
        @Singular("participant")
        List<AllergyIntoleranceParticipantRecord> participant,
        DateTimeRecord lastOccurrence,
        @Singular("note")
        List<AnnotationRecord> note,
        @Singular("reaction")
        List<AllergyIntoleranceReactionRecord> reaction
        ) implements ResourceInterface {

    public AllergyIntoleranceRecord {
        identifier = (identifier == null) ? List.of() : List.copyOf(identifier);
        category = (category == null) ? List.of() : List.copyOf(category);
        participant = (participant == null) ? List.of() : List.copyOf(participant);
        note = (note == null) ? List.of() : List.copyOf(note);
        reaction = (reaction == null) ? List.of() : List.copyOf(reaction);
    }

    @Override
    public ResourceTypeEnum resourceType() {
        return ResourceTypeEnum.ALLERGY_INTOLERANCE;
    }

    @With
    @Builder(toBuilder = true)
    public record AllergyIntoleranceParticipantRecord(
            CodeableConceptRecord function,
            ReferenceRecord actor
            ) {

    }

    @With
    @Builder(toBuilder = true)
    public record AllergyIntoleranceReactionRecord(
            CodeableConceptRecord substance,
            @Singular("manifestation")
            List<CodeableReferenceRecord> manifestation,
            StringRecord description,
            DateTimeRecord onset,
            CodeRecord severity,
            CodeableConceptRecord exposureRoute,
            @Singular("note")
            List<AnnotationRecord> note
            ) {

        public AllergyIntoleranceReactionRecord {
            manifestation = (manifestation == null) ? List.of() : List.copyOf(manifestation);
            note = (note == null) ? List.of() : List.copyOf(note);
        }
    }

}
