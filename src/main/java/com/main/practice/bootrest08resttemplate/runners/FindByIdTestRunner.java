package com.main.practice.bootrest08resttemplate.runners;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;


@Component
@RequiredArgsConstructor
@Profile("findbyid")

//GET method call using the RestTemplate
public class FindByIdTestRunner implements CommandLineRunner {

    private final RestTemplate restTemplate;


    @Override
    public void run(String... args) throws Exception {

        //------------------WAY 01 using getForEntity() -------------------------------------
        //tourist find by id endpoint url

        String endPoint = "http://localhost:8081/tourist/{tid}";

        //consume the endpoint
        //endpoint,expected response type class , any parameter(here tid)
        //getForEntity method return us the response entity so full control on output
        ResponseEntity<String> response = restTemplate.getForEntity(endPoint, String.class, 1000);

        //gather results
        System.out.println("response status code:"+response.getStatusCode());
        System.out.println("response body:"+response.getBody());
        System.out.println("response headers:"+response.getHeaders());

        System.out.println("=========================+=======================+==================+");
        //----------------------------WAY 02 getForObject() ------------------------
        // we will get output no status code and no headers

        String output = restTemplate.getForObject(endPoint, String.class,1000);
        System.out.println("output body:"+output);

        System.out.println("=========================+=======================+==================+");

        //----------------------------WAY 03 exchange() ------------------------
        ResponseEntity<String> getTourist = restTemplate.exchange(endPoint, HttpMethod.GET, null, String.class,1000);

        System.out.println("response status code:"+response.getStatusCode());
        System.out.println("response body:"+getTourist.getBody());



    }
}
