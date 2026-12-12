package com.agroflow.irrigation.platform.u20241a860;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * Entry point of the Netafim Agroflow Platform
 *
 * @author Juan - u20241a860
 */
@SpringBootApplication
@EnableJpaAuditing
public class LeoLabsPlatformApplication {

    /**
     * Starts the Spring Boot application.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(LeoLabsPlatformApplication.class, args);
    }
}
