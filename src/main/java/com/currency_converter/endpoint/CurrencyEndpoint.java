package com.currency_converter.endpoint;

import com.currency_converter.dto.internal.ConversionResult;
import com.currency_converter.dto.soap.ConvertCurrencyRequest;
import com.currency_converter.dto.soap.ConvertCurrencyResponse;
import com.currency_converter.service.CurrencyService;
import lombok.RequiredArgsConstructor;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint
@RequiredArgsConstructor
public class CurrencyEndpoint {

    private static final String NAMESPACE = "http://example.com/currency";
    private final CurrencyService service;

    @PayloadRoot(namespace = NAMESPACE, localPart = "ConvertCurrencyRequest")
    @ResponsePayload
    public ConvertCurrencyResponse convert(
            @RequestPayload ConvertCurrencyRequest request) {

        ConversionResult conversion = service.convert(
                request.getFrom(),
                request.getTo(),
                request.getAmount());

        ConvertCurrencyResponse response = new ConvertCurrencyResponse();
        response.setResult(conversion.result());
        response.setRate(conversion.rate());

        return response;
    }
}