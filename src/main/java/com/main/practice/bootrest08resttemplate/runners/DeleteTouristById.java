package com.main.practice.bootrest08resttemplate.runners;


import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
@Profile("deletetouristbyid")
@RequiredArgsConstructor
public class DeleteTouristById implements CommandLineRunner {

    private final RestTemplate restTemplate;

    @Override
    public void run(String... args) throws Exception {
        String endPoint = "http://localhost:8081/tourist/delete/{id}";

        ResponseEntity<String> res = restTemplate.exchange(endPoint, HttpMethod.DELETE,null,String.class,1009);

        System.out.println(res.getBody());


    }
}
