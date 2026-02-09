package com.currency_converter.service;

import com.currency_converter.dto.internal.ConversionResult;

import java.math.BigDecimal;

public interface CurrencyService {
    ConversionResult convert(String from, String to, BigDecimal amount);
}