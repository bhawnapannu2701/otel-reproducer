package com.example.otel_reproducer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.web.client.RestClient;

@SpringBootApplication
public class DemoApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Override
    public void run(String... args) {
        RestClient client = RestClient.builder()
                .baseUrl("https://httpbin.org")
                .build();

        String response = client.get()
                .uri("/get")
                .retrieve()
                .body(String.class);

        System.out.println("Response: " + response);
    }
}
