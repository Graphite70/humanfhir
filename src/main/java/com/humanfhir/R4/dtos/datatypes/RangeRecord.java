package com.humanfhir.R5.dtos.datatypes;


public record RangeRecord (
//   "low" : { Quantity(SimpleQuantity) }, // I Low limit
//   "high" : { Quantity(SimpleQuantity) } // I High limit
    QuantityRecord low,
    QuantityRecord high
) {

    
}