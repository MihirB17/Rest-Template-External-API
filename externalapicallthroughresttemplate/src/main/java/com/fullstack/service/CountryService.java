package com.fullstack.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
@Slf4j
public class CountryService {

    private final RestTemplate restTemplate;

    String countryInfoURL = "https://jsonmock.hackerrank.com/api/countries";

    String countryInfoURLbyName = "https://jsonmock.hackerrank.com/api/countries?name";

    public String getCountryInfoURL() {
        return restTemplate.getForObject(countryInfoURL, String.class);
    }

    public String getCountryInfoByName(String name) {
        String finalUrl = countryInfoURL + "?name=" + name;
        log.info("Final URL: {}" + finalUrl);
        return restTemplate.getForObject(finalUrl, String.class);
    }
}
