package com.forexnet.swiftmessageservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class SwiftMessageServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(SwiftMessageServiceApplication.class, args);
    }

}
