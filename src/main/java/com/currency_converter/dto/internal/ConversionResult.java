package com.currency_converter.dto.internal;

import java.math.BigDecimal;

public record ConversionResult(BigDecimal result, BigDecimal rate) {
}