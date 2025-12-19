package com.main.practice.bootrest08resttemplate.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

@Configuration
public class TemplateConfig {
        //----> instead of this use the apache httpclient for the RestTemplate so it will works fine with the all the rq
//    @Bean
//    public RestTemplate restTemplate() {
//        return new RestTemplate();
//    }

    //works for all
    @Bean
    public RestTemplate restTemplate() {
        HttpComponentsClientHttpRequestFactory factory = new HttpComponentsClientHttpRequestFactory();
        return new RestTemplate(factory);
    }
}
