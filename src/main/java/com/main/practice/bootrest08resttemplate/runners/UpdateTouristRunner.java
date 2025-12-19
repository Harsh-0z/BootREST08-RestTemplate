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
@Profile("updatetourist")
@RequiredArgsConstructor
public class UpdateTouristRunner implements CommandLineRunner {

    private final RestTemplate restTemplate;

    //update the full tourist object info
    @Override
    public void run(String... args) throws Exception {
        String endpointURL = "http://localhost:8081/tourist/update/{id}";

        // create the updated data you want to update

        UpdateTouristDto  updateTouristDto = new UpdateTouristDto();
        updateTouristDto.setDob(LocalDate.of(1999,9,9));
        updateTouristDto.setTname("AjayRaj");
        updateTouristDto.setTaddrs("Delhi");
        updateTouristDto.setVersion(3);
        updateTouristDto.setExpenditure(9999.0);
        updateTouristDto.setStartlocation("Delhi");
        updateTouristDto.setEndlocation("Everest Base Camp");

        ResponseEntity<RegisterTouristResDto> res = restTemplate.exchange(endpointURL, HttpMethod.PUT,new HttpEntity<>(updateTouristDto),RegisterTouristResDto.class,1000);

        RegisterTouristResDto registerTouristResDto = res.getBody();

        if(registerTouristResDto.getTname().equals("AjayRaj")){
            System.out.println("AjayRaj is updated");
        }



    }
}
