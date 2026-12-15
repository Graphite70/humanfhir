package com.humanfhir.R5.dtos.datatypes;


public record RatioRangeRecord (
//   "lowNumerator" : { Quantity(SimpleQuantity) }, // I Low Numerator limit
//   "highNumerator" : { Quantity(SimpleQuantity) }, // I High Numerator limit
//   "denominator" : { Quantity(SimpleQuantity) } // I Denominator value
    QuantityRecord lowNumerator,
    QuantityRecord highNumerator,
    QuantityRecord denominator
) {
    
}