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
        List<ReferenceRecord> basedOn,
        List<ObservationTriggeredByRecord> triggeredBy,
        List<ReferenceRecord> partOf,
        CodeRecord status,
        List<CodeableConceptRecord> category,
        CodeableConceptRecord code,
        ReferenceRecord subject,
        List<ReferenceRecord> focus,
        ReferenceRecord encounter,
        DateTimeRecord effectiveDateTime,
        PeriodRecord effectivePeriod,
        TimingRecord effectiveTiming,
        InstantRecord effectiveInstant,
        InstantRecord issued,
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
        List<CodeableConceptRecord> interpretation,
        AnnotationRecord note,
        CodeableConceptRecord bodySite,
        ReferenceRecord bodyStructure,
        CodeableConceptRecord method,
        ReferenceRecord specimen,
        ReferenceRecord device,
        List<ObservationReferenceRangeRecord> referenceRange,
        List<ReferenceRecord> hasMember,
        List<ReferenceRecord> derivedFrom,
        List<ObservationComponentRecord> component
        ) implements ResourceInterface {

        @Override
        public ResourceTypeEnum resourceType() {
            throw new UnsupportedOperationException("Not supported yet.");
        }

        public record ObservationTriggeredByRecord(
            ReferenceRecord observation,
            CodeRecord type,
            StringRecord reason
            ) {

        }

        public record ObservationReferenceRangeRecord(
            QuantityRecord low,
            QuantityRecord high,
            CodeableConceptRecord normalValue,
            CodeableConceptRecord type,
            List<CodeableConceptRecord> appliesTo,
            RangeRecord age,
            MarkdownRecord text
            ) {

        }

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
            List<CodeableConceptRecord> interpretation,
            List<ObservationReferenceRangeRecord> referenceRange
            ) {

        }
}
