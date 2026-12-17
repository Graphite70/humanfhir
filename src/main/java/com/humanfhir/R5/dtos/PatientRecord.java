package com.humanfhir.R5.dtos;

import java.time.LocalDateTime;
import java.util.List;
import lombok.Builder;
import lombok.With;
import lombok.Singular;

import com.humanfhir.R5.dtos.datatypes.AddressRecord;
import com.humanfhir.R5.dtos.datatypes.AttachmentRecord;
import com.humanfhir.R5.dtos.datatypes.CodeableConceptRecord;
import com.humanfhir.R5.dtos.datatypes.ContactPointRecord;
import com.humanfhir.R5.dtos.datatypes.ContactRecord;
import com.humanfhir.R5.dtos.datatypes.HumanNameRecord;
import com.humanfhir.R5.dtos.datatypes.IdentifierRecord;
import com.humanfhir.R5.dtos.datatypes.PeriodRecord;
import com.humanfhir.R5.dtos.datatypes.ReferenceRecord;
import com.humanfhir.R5.dtos.primitivetypes.CodeRecord;
import com.humanfhir.R5.dtos.primitivetypes.DateRecord;
import com.humanfhir.R5.dtos.primitivetypes.DateTimeRecord;
import com.humanfhir.R5.dtos.primitivetypes.IntegerRecord;
import com.humanfhir.enums.GenderEnum;
import com.humanfhir.enums.MaritalStatusEnum;
import com.humanfhir.enums.ResourceTypeEnum;

public record PatientRecord(

        IdentifierRecord identifier,
        Boolean active,
        HumanNameRecord name,
        @Singular("telecom") List<ContactPointRecord> telecom,
        CodeRecord gender,
        DateRecord birthDate,
        Boolean deceasedBoolean,
        DateTimeRecord deceasedDateTime,
        @Singular("address") List<AddressRecord> address,
        CodeableConceptRecord maritalStatus,
        Boolean multipleBirthBoolean,
        IntegerRecord multipleBirthInteger,
        @Singular("photo") List<AttachmentRecord> photo,
        @Singular("contact") List<PatientContactRecord> contact,
        @Singular("communication") List<PatientCommunicationRecord> communication,
        @Singular("generalPractitioner") List<ReferenceRecord> generalPractitioner,
        ReferenceRecord managingOrganization,
        @Singular("link") List<PatientLinkRecord> link 

        ) implements ResourceInterface {

    public PatientRecord {
        telecom = (telecom == null) ? List.of() : List.copyOf(telecom);
        address = (address == null) ? List.of() : List.copyOf(address);
        photo = (photo == null) ? List.of() : List.copyOf(photo);
        contact = (contact == null) ? List.of() : List.copyOf(contact);
        communication = (communication == null) ? List.of() : List.copyOf(communication);
        generalPractitioner = (generalPractitioner == null) ? List.of() : List.copyOf(generalPractitioner);
        link = (link == null) ? List.of() : List.copyOf(link);
    }

    @Override
    public ResourceTypeEnum resourceType() {
        return ResourceTypeEnum.PATIENT;
    }

    public record PatientContactRecord ( 

                List<CodeableConceptRecord> relationship,
                HumanNameRecord name,
                List<ContactPointRecord> telecom,
                AddressRecord address,
                CodeRecord gender,
                ReferenceRecord organization,
                PeriodRecord period
            ) {
    }

    public record PatientCommunicationRecord (

        CodeableConceptRecord language,
        Boolean preferred
    ) {

    }

    public record PatientLinkRecord (

        ReferenceRecord other,
        CodeRecord type
    ) {

    }
}
