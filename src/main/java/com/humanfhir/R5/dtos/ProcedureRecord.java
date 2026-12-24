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
import com.humanfhir.R5.dtos.datatypes.TimingRecord;
import com.humanfhir.R5.dtos.primitivetypes.CanonicalRecord;
import com.humanfhir.R5.dtos.primitivetypes.CodeRecord;
import com.humanfhir.R5.dtos.primitivetypes.DateTimeRecord;
import com.humanfhir.R5.dtos.primitivetypes.StringRecord;
import com.humanfhir.enums.ResourceTypeEnum;

import lombok.Builder;
import lombok.Singular;
import lombok.With;

@With
@Builder(toBuilder = true)
public record ProcedureRecord(
        @Singular("identifier")
        List<IdentifierRecord> identifier,
        @Singular("instantiatesCanonical")
        List<CanonicalRecord> instantiatesCanonical,
        @Singular("basedOn")
        List<ReferenceRecord> basedOn,
        @Singular("partOf")
        List<ReferenceRecord> partOf,
        CodeRecord status,
        CodeableConceptRecord statusReason,
        @Singular("category")
        List<CodeableConceptRecord> category,
        CodeableConceptRecord code,
        ReferenceRecord subject,
        ReferenceRecord focus,
        ReferenceRecord encounter,
        DateTimeRecord occurrenceDateTime,
        PeriodRecord occurrencePeriod,
        StringRecord occurrenceString,
        AgeRecord occurrenceAge,
        RangeRecord occurrenceRange,
        TimingRecord occurrenceTiming,
        DateTimeRecord recorded,
        ReferenceRecord recorder,
        Boolean reportedBoolean,
        ReferenceRecord reportedReference,
        @Singular("performer")
        List<ProcedurePerformerRecord> performer,
        ReferenceRecord location,
        @Singular("reason")
        List<CodeableReferenceRecord> reason,
        @Singular("bodySite")
        List<CodeableConceptRecord> bodySite,
        CodeableConceptRecord outcome,
        @Singular("report")
        List<ReferenceRecord> report,
        @Singular("complication")
        List<CodeableReferenceRecord> complication,
        @Singular("followUp")
        List<CodeableConceptRecord> followUp,
        @Singular("note")
        List<AnnotationRecord> note,
        @Singular("focalDevice")
        List<ProcedureFocalDeviceRecord> focalDevice,
        @Singular("used")
        List<CodeableReferenceRecord> used,
        @Singular("supportingInfo")
        List<ReferenceRecord> supportingInfo
        ) implements ResourceInterface {

    public ProcedureRecord {
        identifier = (identifier == null) ? List.of() : List.copyOf(identifier);
        instantiatesCanonical = (instantiatesCanonical == null) ? List.of() : List.copyOf(instantiatesCanonical);
        basedOn = (basedOn == null) ? List.of() : List.copyOf(basedOn);
        partOf = (partOf == null) ? List.of() : List.copyOf(partOf);
        category = (category == null) ? List.of() : List.copyOf(category);
        performer = (performer == null) ? List.of() : List.copyOf(performer);
        reason = (reason == null) ? List.of() : List.copyOf(reason);
        bodySite = (bodySite == null) ? List.of() : List.copyOf(bodySite);
        report = (report == null) ? List.of() : List.copyOf(report);
        complication = (complication == null) ? List.of() : List.copyOf(complication);
        followUp = (followUp == null) ? List.of() : List.copyOf(followUp);
        note = (note == null) ? List.of() : List.copyOf(note);
        focalDevice = (focalDevice == null) ? List.of() : List.copyOf(focalDevice);
        used = (used == null) ? List.of() : List.copyOf(used);
        supportingInfo = (supportingInfo == null) ? List.of() : List.copyOf(supportingInfo);
    }

    @Override
    public ResourceTypeEnum resourceType() {
        return ResourceTypeEnum.PROCEDURE;
    }

    @With
    @Builder(toBuilder = true)
    public record ProcedurePerformerRecord(
            CodeableConceptRecord function,
            ReferenceRecord actor,
            ReferenceRecord onBehalfOf,
            PeriodRecord period
            ) {

    }

    @With
    @Builder(toBuilder = true)
    public record ProcedureFocalDeviceRecord(
            CodeableConceptRecord action,
            ReferenceRecord manipulated
            ) {

    }
}
