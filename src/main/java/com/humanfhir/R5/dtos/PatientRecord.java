package com.humanfhir.R5.dtos;

import java.time.LocalDateTime;
import java.util.List;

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
        List<ContactPointRecord> telecom,
        CodeRecord gender,
        DateRecord birthDate,
        Boolean deceasedBoolean,
        DateTimeRecord deceasedDateTime,
        List<AddressRecord> address,
        CodeableConceptRecord maritalStatus,
        Boolean multipleBirthBoolean,
        IntegerRecord multipleBirthInteger,
        List<AttachmentRecord> photo,
        List<PatientContactRecord> contact,
        List<PatientCommunicationRecord> communication,
        List<ReferenceRecord> generalPractitioner,
        ReferenceRecord managingOrganization,
        List<PatientLinkRecord> link 

        ) implements ResourceInterface {

    public PatientRecord {

        contact = (contact == null) ? List.of() : List.copyOf(contact);

    }

    @Override
    public ResourceTypeEnum resourceType() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'resourceType'");
    }

    public record PatientContactRecord ( // A contact party (e.g. guardian, partner, friend) for the patient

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
