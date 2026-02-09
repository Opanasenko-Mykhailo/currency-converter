package com.currency_converter.dto.rest;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Map;

@Data
public class ExchangeRateResponse {

    private String result;
    private String base_code;

    @JsonProperty("rates")
    private Map<String, BigDecimal> rates;
}