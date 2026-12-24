package com.humanfhir.R5.dtos;

import java.util.List;

import com.humanfhir.R5.dtos.datatypes.AnnotationRecord;
import com.humanfhir.R5.dtos.datatypes.AttachmentRecord;
import com.humanfhir.R5.dtos.datatypes.CodeableConceptRecord;
import com.humanfhir.R5.dtos.datatypes.IdentifierRecord;
import com.humanfhir.R5.dtos.datatypes.PeriodRecord;
import com.humanfhir.R5.dtos.datatypes.QuantityRecord;
import com.humanfhir.R5.dtos.datatypes.RangeRecord;
import com.humanfhir.R5.dtos.datatypes.RatioRecord;
import com.humanfhir.R5.dtos.datatypes.ReferenceRecord;
import com.humanfhir.R5.dtos.datatypes.SampledDataRecord;
import com.humanfhir.R5.dtos.datatypes.TimingRecord;
import com.humanfhir.R5.dtos.primitivetypes.CanonicalRecord;
import com.humanfhir.R5.dtos.primitivetypes.CodeRecord;
import com.humanfhir.R5.dtos.primitivetypes.DateTimeRecord;
import com.humanfhir.R5.dtos.primitivetypes.InstantRecord;
import com.humanfhir.R5.dtos.primitivetypes.IntegerRecord;
import com.humanfhir.R5.dtos.primitivetypes.MarkdownRecord;
import com.humanfhir.R5.dtos.primitivetypes.StringRecord;
import com.humanfhir.R5.dtos.primitivetypes.TimeRecord;
import com.humanfhir.enums.ResourceTypeEnum;

import lombok.Builder;
import lombok.With;
import lombok.Singular;

@With
@Builder(toBuilder = true)
public record ObservationRecord(
        IdentifierRecord identifier,
        CanonicalRecord instantiatesCanonical,
        ReferenceRecord instantiatesReference,
        @Singular("basedOn")
        List<ReferenceRecord> basedOn,
        @Singular("triggeredBy")
        List<ObservationTriggeredByRecord> triggeredBy,
        @Singular("partOf")
        List<ReferenceRecord> partOf,
        CodeRecord status,
        @Singular("category")
        List<CodeableConceptRecord> category,
        CodeableConceptRecord code,
        ReferenceRecord subject,
        @Singular("focus")
        List<ReferenceRecord> focus,
        ReferenceRecord encounter,
        DateTimeRecord effectiveDateTime,
        PeriodRecord effectivePeriod,
        TimingRecord effectiveTiming,
        InstantRecord effectiveInstant,
        InstantRecord issued,
        @Singular("performer")
        List<ReferenceRecord> performer,
        QuantityRecord valueQuantity,
        CodeableConceptRecord valueCodeableConcept,
        StringRecord valueString,
        Boolean valueBoolean,
        IntegerRecord valueInteger,
        RangeRecord valueRange,
        RatioRecord valueRatio,
        SampledDataRecord valueSampledData,
        TimeRecord valueTime,
        DateTimeRecord valueDateTime,
        PeriodRecord valuePeriod,
        AttachmentRecord valueAttachment,
        ReferenceRecord valueReference,
        CodeableConceptRecord dataAbsentReason,
        @Singular("interpretation")
        List<CodeableConceptRecord> interpretation,
        AnnotationRecord note,
        CodeableConceptRecord bodySite,
        ReferenceRecord bodyStructure,
        CodeableConceptRecord method,
        ReferenceRecord specimen,
        ReferenceRecord device,
        @Singular("referenceRange")
        List<ObservationReferenceRangeRecord> referenceRange,
        @Singular("hasMember")
        List<ReferenceRecord> hasMember,
        @Singular("derivedFrom")
        List<ReferenceRecord> derivedFrom,
        @Singular("component")
        List<ObservationComponentRecord> component
        ) implements ResourceInterface {

    public ObservationRecord {
        basedOn = (basedOn == null) ? List.of() : List.copyOf(basedOn);
        triggeredBy = (triggeredBy == null) ? List.of() : List.copyOf(triggeredBy);
        partOf = (partOf == null) ? List.of() : List.copyOf(partOf);
        category = (category == null) ? List.of() : List.copyOf(category);
        focus = (focus == null) ? List.of() : List.copyOf(focus);
        performer = (performer == null) ? List.of() : List.copyOf(performer);
        interpretation = (interpretation == null) ? List.of() : List.copyOf(interpretation);
        referenceRange = (referenceRange == null) ? List.of() : List.copyOf(referenceRange);
        hasMember = (hasMember == null) ? List.of() : List.copyOf(hasMember);
        derivedFrom = (derivedFrom == null) ? List.of() : List.copyOf(derivedFrom);
        component = (component == null) ? List.of() : List.copyOf(component);
    }

    @Override
    public ResourceTypeEnum resourceType() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @With
    @Builder(toBuilder = true)
    public record ObservationTriggeredByRecord(
            ReferenceRecord observation,
            CodeRecord type,
            StringRecord reason
            ) {

    }

    @With
    @Builder(toBuilder = true)
    public record ObservationReferenceRangeRecord(
            QuantityRecord low,
            QuantityRecord high,
            CodeableConceptRecord normalValue,
            CodeableConceptRecord type,
            @Singular("appliesTo")
            List<CodeableConceptRecord> appliesTo,
            RangeRecord age,
            MarkdownRecord text
            ) {

        public ObservationReferenceRangeRecord {
            appliesTo = (appliesTo == null) ? List.of() : List.copyOf(appliesTo);
        }

    }

    @With
    @Builder(toBuilder = true)
    public record ObservationComponentRecord(
            CodeableConceptRecord code,
            QuantityRecord valueQuantity,
            CodeableConceptRecord valueCodeableConcept,
            StringRecord valueString,
            Boolean valueBoolean,
            IntegerRecord valueInteger,
            RangeRecord valueRange,
            RatioRecord valueRation,
            SampledDataRecord valueSampledDate,
            TimeRecord valueTime,
            DateTimeRecord valueDateTime,
            PeriodRecord valuePeriod,
            AttachmentRecord valueAttachment,
            ReferenceRecord valueReference,
            CodeableConceptRecord dataAbsentReason,
            @Singular("interpretation")
            List<CodeableConceptRecord> interpretation,
            @Singular("referenceRange")
            List<ObservationReferenceRangeRecord> referenceRange
            ) {

        public ObservationComponentRecord {
            interpretation = (interpretation == null) ? List.of() : List.copyOf(interpretation);
            referenceRange = (referenceRange == null) ? List.of() : List.copyOf(referenceRange);

        }

    }
}
