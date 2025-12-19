package com.main.practice.bootrest08resttemplate.runners;


import com.main.practice.bootrest08resttemplate.dtos.RegisterTouristResDto;
import com.main.practice.bootrest08resttemplate.dtos.UpdateTouristDto;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;

@Component
@Profile("patchtourist")
@RequiredArgsConstructor
public class PatchTouristRunner implements CommandLineRunner {
    private final RestTemplate restTemplate;


    @Override
    public void run(String... args) throws Exception {
        String endpointURL = "http://localhost:8081/tourist/modify/{id}";

        // create the updated data you want to update

        UpdateTouristDto updateddto = new UpdateTouristDto();
        updateddto.setExpenditure(19999.0);
        updateddto.setVersion(5);


        ResponseEntity<RegisterTouristResDto> res = restTemplate.exchange(endpointURL, HttpMethod.PATCH,new HttpEntity<>(updateddto),RegisterTouristResDto.class,1000);


        RegisterTouristResDto registerdto = res.getBody();

        System.out.println(registerdto.getExpenditure());





    }
}
