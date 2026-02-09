package com.currency_converter.dto.soap;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@XmlRootElement(name = "ConvertCurrencyResponse", namespace = "http://example.com/currency")
@XmlAccessorType(XmlAccessType.FIELD)
public class ConvertCurrencyResponse {
    private BigDecimal result;
    private BigDecimal rate;
}