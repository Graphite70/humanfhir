package com.humanfhir.R5.dtos.datatypes;

import com.humanfhir.R5.dtos.primitivetypes.DateTimeRecord;

public record PeriodRecord(
//   "start" : "<dateTime>", // I Starting time with inclusive boundary
//   "end" : "<dateTime>" // I End time with inclusive boundary, if not ongoing
    DateTimeRecord start,
    DateTimeRecord end
) {

}
