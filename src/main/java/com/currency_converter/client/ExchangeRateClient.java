package com.currency_converter.client;

import com.currency_converter.dto.rest.ExchangeRateResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ExchangeRateClient {

    private final RestTemplate restTemplate = new RestTemplate();

    public ExchangeRateResponse getRates(String base) {
        return restTemplate.getForObject(
                "https://open.er-api.com/v6/latest/{base}",
                ExchangeRateResponse.class,
                base);
    }
}
