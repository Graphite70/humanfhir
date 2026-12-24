package com.humanfhir.R5.dtos;

import java.util.List;
import lombok.Builder;
import lombok.With;
import lombok.Singular;

import com.humanfhir.R5.dtos.datatypes.AddressRecord;
import com.humanfhir.R5.dtos.datatypes.AttachmentRecord;
import com.humanfhir.R5.dtos.datatypes.CodeableConceptRecord;
import com.humanfhir.R5.dtos.datatypes.ContactPointRecord;
import com.humanfhir.R5.dtos.datatypes.HumanNameRecord;
import com.humanfhir.R5.dtos.datatypes.IdentifierRecord;
import com.humanfhir.R5.dtos.datatypes.PeriodRecord;
import com.humanfhir.R5.dtos.datatypes.ReferenceRecord;
import com.humanfhir.R5.dtos.primitivetypes.CodeRecord;
import com.humanfhir.R5.dtos.primitivetypes.DateRecord;
import com.humanfhir.R5.dtos.primitivetypes.DateTimeRecord;
import com.humanfhir.enums.ResourceTypeEnum;

@With
@Builder(toBuilder = true)
public record PractitionerRecord(
        IdentifierRecord identifier,
        Boolean active,
        HumanNameRecord name,
        @Singular("telecom")
        List<ContactPointRecord> telecom,
        CodeRecord gender,
        DateRecord birthDate,
        Boolean deceasedBoolean,
        DateTimeRecord deceasedDateTime,
        @Singular("address")
        List<AddressRecord> address,
        @Singular("photo")
        List<AttachmentRecord> photo,
        @Singular("qualification")
        List<PractitionerQualificationRecord> qualification,
        @Singular("communication")
        List<PractitionerCommunicationRecord> communication
        ) implements ResourceInterface {

    public PractitionerRecord {
        telecom = (telecom == null) ? List.of() : List.copyOf(telecom);
        address = (address == null) ? List.of() : List.copyOf(address);
        photo = (photo == null) ? List.of() : List.copyOf(photo);
        qualification = (qualification == null) ? List.of() : List.copyOf(qualification);
        communication = (communication == null) ? List.of() : List.copyOf(communication);

    }

    @Override
    public ResourceTypeEnum resourceType() {
        return ResourceTypeEnum.PRACTITIONER;
    }

    @With
    @Builder(toBuilder = true)
    public record PractitionerQualificationRecord(
            @Singular("identifier")
            List<IdentifierRecord> identifier,
            CodeableConceptRecord code,
            PeriodRecord period,
            ReferenceRecord issuer
            ) {

        public PractitionerQualificationRecord {
            identifier = (identifier == null) ? List.of() : List.copyOf(identifier);
        }

    }

    @With
    @Builder(toBuilder = true)
    public record PractitionerCommunicationRecord(
            CodeableConceptRecord language,
            Boolean preferred
            ) {

    }

}
