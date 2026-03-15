package com.forexnet.nettingservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class NettingServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(NettingServiceApplication.class, args);
    }

}
