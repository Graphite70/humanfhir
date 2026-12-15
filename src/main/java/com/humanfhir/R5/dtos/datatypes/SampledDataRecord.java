package com.humanfhir.R5.dtos.datatypes;

import com.humanfhir.R5.dtos.primitivetypes.CanonicalRecord;
import com.humanfhir.R5.dtos.primitivetypes.CodeRecord;
import com.humanfhir.R5.dtos.primitivetypes.DecimalRecord;
import com.humanfhir.R5.dtos.primitivetypes.PositiveIntRecord;

public record SampledDataRecord (
//   "origin" : { Quantity(SimpleQuantity) }, // R!  Zero value and units
//   "interval" : <decimal>, // I Number of intervalUnits between samples
//   "intervalUnit" : "<code>", // R!  The measurement unit of the interval between samples
//   "factor" : <decimal>, // Multiply data by this before adding to origin
//   "lowerLimit" : <decimal>, // Lower limit of detection
//   "upperLimit" : <decimal>, // Upper limit of detection
//   "dimensions" : "<positiveInt>", // R!  Number of sample points at each time point
//   "codeMap" : "<canonical(ConceptMap)>", // Defines the codes used in the data
//   "offsets" : "<string>", // I Offsets, typically in time, at which data values were taken
//   "data" : "<string>" // Decimal values with spaces, or "E" | "U" | "L", or another code
        QuantityRecord origin,
        DecimalRecord interval,
        CodeRecord intervalUnit,
        DecimalRecord factor,
        DecimalRecord lowerLimit,
        DecimalRecord upperLimit,
        PositiveIntRecord dimensions,
        CanonicalRecord codeMap,
        StringRecord offsets,
        StringRecord data
        ) {

}
