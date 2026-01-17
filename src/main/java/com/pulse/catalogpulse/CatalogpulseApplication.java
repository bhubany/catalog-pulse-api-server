package com.pulse.catalogpulse;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.pulse")
public class CatalogpulseApplication {

  public static void main(String[] args) {
    SpringApplication.run(CatalogpulseApplication.class, args);
  }
}
