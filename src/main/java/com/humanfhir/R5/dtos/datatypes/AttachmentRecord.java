package com.humanfhir.R5.dtos.datatypes;

import com.humanfhir.R5.dtos.primitivetypes.Base64BinaryRecord;
import com.humanfhir.R5.dtos.primitivetypes.CodeRecord;
import com.humanfhir.R5.dtos.primitivetypes.DateTimeRecord;
import com.humanfhir.R5.dtos.primitivetypes.DecimalRecord;
import com.humanfhir.R5.dtos.primitivetypes.Integer64Record;
import com.humanfhir.R5.dtos.primitivetypes.PositiveIntRecord;
import com.humanfhir.R5.dtos.primitivetypes.StringRecord;
import com.humanfhir.R5.dtos.primitivetypes.UrlRecord;

import lombok.Builder;
import lombok.With;

@With
@Builder(toBuilder = true)
public record AttachmentRecord (
    CodeRecord contentType,
    CodeRecord language,
    Base64BinaryRecord data,
    UrlRecord url,
    Integer64Record size,
    Base64BinaryRecord hash,
    StringRecord title,
    DateTimeRecord creation,
    PositiveIntRecord height,
    PositiveIntRecord width,
    PositiveIntRecord frames,
    DecimalRecord durtion,
    PositiveIntRecord pages
) {
    
}