package org.example.productservice.configurations;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
@Configuration
public class Appliconfig {
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
