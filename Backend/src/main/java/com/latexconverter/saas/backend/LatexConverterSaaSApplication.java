package com.latexconverter.saas.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class LatexConverterSaaSApplication {

    public static void main(String[] args) {
        SpringApplication.run(LatexConverterSaaSApplication.class, args);
    }
}
