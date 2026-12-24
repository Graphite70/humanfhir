package com.humanfhir.R5.dtos;

import com.humanfhir.enums.ResourceTypeEnum;

public sealed interface ResourceInterface permits PatientRecord,
                                                 PractitionerRecord,
                                                ConceptMapRecord, 
                                                ObservationRecord,
                                                OrganizationRecord,
                                                EncounterRecord,
                                                ConditionRecord,
                                                AllergyIntoleranceRecord,
                                                ProcedureRecord
                                                 {
    ResourceTypeEnum resourceType();
}
