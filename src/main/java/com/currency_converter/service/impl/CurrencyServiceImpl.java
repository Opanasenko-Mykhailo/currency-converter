package com.currency_converter.service.impl;

import com.currency_converter.dto.rest.ExchangeRateResponse;
import com.currency_converter.service.CurrencyService;
import com.currency_converter.client.ExchangeRateClient;
import com.currency_converter.dto.internal.ConversionResult;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
@RequiredArgsConstructor
public class CurrencyServiceImpl implements CurrencyService {

    private final ExchangeRateClient client;

    public ConversionResult convert(String from, String to, BigDecimal amount) {

        ExchangeRateResponse response = client.getRates("USD");

        BigDecimal fromRate = response.getRates().get(from);
        BigDecimal toRate = response.getRates().get(to);

        if (fromRate == null || toRate == null) {
            throw new IllegalArgumentException("Unsupported currency");
        }

        BigDecimal rate = toRate.divide(fromRate, 6, RoundingMode.HALF_UP);
        BigDecimal result = amount.multiply(rate);

        return new ConversionResult(result, rate);
    }
}