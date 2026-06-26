package com.spring.practice.apgateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class ApgatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(ApgatewayApplication.class, args);
    }

}
