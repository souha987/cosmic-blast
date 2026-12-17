package com.cosmicblast;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties
public class CosmicBlastApplication {
    public static void main(String[] args) {

        SpringApplication.run(CosmicBlastApplication.class, args);

    }
}
