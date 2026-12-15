package com.humanfhir.R5.dtos.datatypes;


public record RatioRecord (
//   "numerator" : { Quantity }, // I Numerator value
//   "denominator" : { Quantity(SimpleQuantity) } // I Denominator value
    QuantityRecord numerator,
    QuantityRecord denominator
) {
    
}