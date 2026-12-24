package com.humanfhir.R5.dtos;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import com.humanfhir.R5.dtos.datatypes.CodeableConceptRecord;
import com.humanfhir.R5.dtos.datatypes.CodeableReferenceRecord;
import com.humanfhir.R5.dtos.datatypes.DurationRecord;
import com.humanfhir.R5.dtos.datatypes.IdentifierRecord;
import com.humanfhir.R5.dtos.datatypes.PeriodRecord;
import com.humanfhir.R5.dtos.datatypes.ReferenceRecord;
import com.humanfhir.R5.dtos.metadatatypes.VirtualServiceDetailRecord;
import com.humanfhir.R5.dtos.primitivetypes.CodeRecord;
import com.humanfhir.R5.dtos.primitivetypes.DateTimeRecord;
import com.humanfhir.enums.ResourceTypeEnum;

import lombok.Builder;
import lombok.With;

@With
@Builder(toBuilder = true)
public record EncounterRecord(
        List<IdentifierRecord> identifier,
        CodeRecord status,
        @JsonProperty("class")
        List<CodeableConceptRecord> classItem,
        CodeableConceptRecord priority,
        List<CodeableConceptRecord> type,
        List<CodeableReferenceRecord> serviceType,
        ReferenceRecord subject,
        CodeableConceptRecord subjectStatus,
        List<ReferenceRecord> episodeOfCare,
        List<ReferenceRecord> basedOn,
        List<ReferenceRecord> careTeam,
        ReferenceRecord partOf,
        ReferenceRecord serviceProvider,
        EncounterParticipantRecord participant,
        List<ReferenceRecord> appointment,
        List<VirtualServiceDetailRecord> virtualService,
        PeriodRecord actualPeriod,
        DateTimeRecord plannedStartDate,
        DateTimeRecord plannedEndDate,
        DurationRecord length,
        List<EncounterReasonRecord> reason,
        List<EncounterDiagnosisRecord> diagnosis,
        List<ReferenceRecord> acount,
        List<CodeableConceptRecord> dietPreference,
        List<CodeableConceptRecord> specialArrangment,
        List<CodeableConceptRecord> specialCourtesy,
        EncounterAdmissionRecord admission,
        List<EncounterLocationRecord> location
        ) implements ResourceInterface {

    @Override
    public ResourceTypeEnum resourceType() {
        return ResourceTypeEnum.ENCOUNTER;
    }

    @With
    @Builder(toBuilder = true)
    public record EncounterParticipantRecord(
            List<CodeableConceptRecord> type,
            PeriodRecord period,
            ReferenceRecord actor
            ) {

    }

    @With
    @Builder(toBuilder = true)
    public record EncounterReasonRecord(
            List<CodeableConceptRecord> use,
            List<CodeableReferenceRecord> value
            ) {

    }

    @With
    @Builder(toBuilder = true)
    public record EncounterDiagnosisRecord(
            List<CodeableReferenceRecord> condition,
            List<CodeableConceptRecord> use
            ) {

    }

    @With
    @Builder(toBuilder = true)
    public record EncounterAdmissionRecord(
            IdentifierRecord perAdmissionIdentifier,
            ReferenceRecord origin,
            CodeableConceptRecord admiSource,
            CodeableConceptRecord reAdmission,
            ReferenceRecord desitination,
            CodeableConceptRecord dischargeDisposition
            ) {

    }

    @With
    @Builder(toBuilder = true)
    public record EncounterLocationRecord(
            ReferenceRecord location,
            CodeRecord status,
            CodeableConceptRecord form,
            PeriodRecord period
            ) {

    }
}
