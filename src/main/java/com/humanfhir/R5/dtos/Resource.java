package com.humanfhir.R5.dtos;

import com.humanfhir.enums.ResourceTypeEnum;

public sealed interface Resource permits PatientRecord, PractitionerRecord, ConceptMap {
    ResourceTypeEnum resourceType();
}
