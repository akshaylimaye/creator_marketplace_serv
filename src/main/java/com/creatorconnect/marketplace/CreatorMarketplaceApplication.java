package com.creatorconnect.marketplace;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class CreatorMarketplaceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CreatorMarketplaceApplication.class, args);
        System.out.println("==============================================");
        System.out.println("Creator Marketplace Backend Started Successfully!");
        System.out.println("API Base URL: http://localhost:8080/api");
        System.out.println("==============================================");
    }
}
