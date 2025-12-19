package com.main.practice.bootrest08resttemplate.runners;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.main.practice.bootrest08resttemplate.dtos.RegisterTouristDto;
import com.main.practice.bootrest08resttemplate.dtos.RegisterTouristResDto;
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
@Profile("registertourist")
@RequiredArgsConstructor
public class RegisterTouristRunner implements CommandLineRunner {

    private final RestTemplate restTemplate;


    @Override
    public void run(String... args) throws Exception {
        RegisterTouristDto registerTouristDto = RegisterTouristDto.builder()
                .tname("Harsh")
                .taddrs("near savita hospital shreeji department")
                .dob(LocalDate.of(2003,4,12))
                .startlocation("vadodara")
                .endlocation("shimla")
                .expenditure(33545.00)
                .build();


        String endPoint = "http://localhost:8081/tourist";


        // exchange method upgrade of the previous method one and all no xxxForObject xxxForEntity

        //1.endpoint url
        //2.method type
        //3.any rq body if we want to send
        //4.response type class
        //5.path parameters

        ResponseEntity<RegisterTouristResDto> registerTouristResponse = restTemplate.exchange(endPoint, HttpMethod.POST, new HttpEntity<>(registerTouristDto), RegisterTouristResDto.class);

        RegisterTouristResDto res = registerTouristResponse.getBody();  // it will return the object of type RegisterTouristDto

        System.out.println(res);


        System.out.println("====================+=======================+=========================+");

        //if we take ResponseEntity type as String it will give us the raw json


        ResponseEntity<String> rawJSON = restTemplate.exchange(endPoint, HttpMethod.POST, new HttpEntity<>(registerTouristDto), String.class);

        // here we will get the rawJson and we are using ObjectMapper to convert it to java class obj manually
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule()); // IMPORTANT for LocalDate
        RegisterTouristResDto obj =  mapper.readValue(rawJSON.getBody(), RegisterTouristResDto.class);

        System.out.println(obj);



    }
}
