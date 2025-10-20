package com.familybudget.analitic;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

@SpringBootApplication
@RestController
@RequestMapping("/analitic")
public class AnaliticServiceApplication {

    @GetMapping("/hello")
    public String hello() {
        return "Hello from Analitic Service!";
    }

    public static void main(String[] args) {
        SpringApplication.run(AnaliticServiceApplication.class, args);
    }
}