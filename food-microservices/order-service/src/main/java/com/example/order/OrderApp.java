package com.example.order;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import java.util.*;

@SpringBootApplication
public class OrderApp {
    public static void main(String[] args) {
        SpringApplication.run(OrderApp.class, args);
    }

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}

@RestController
@RequestMapping("/orders")
class OrderController {
    private final List<String> orders = new ArrayList<>();
    private final RestTemplate restTemplate;
    private static final String MENU_SERVICE_URL = "http://localhost:8081/menu/price?item=";

    public OrderController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @PostMapping
    public String createOrder(@RequestParam String customer, @RequestParam String item) {
        try {
            Double price = restTemplate.getForObject(MENU_SERVICE_URL + item, Double.class);
            orders.add(customer + ":" + item);
            return "Order for " + item + " costs " + price + " EGP";
        } catch (HttpClientErrorException.NotFound e) {
            return "Error: not on the menu";
        } catch (Exception e) {
            return "Error: Menu Service is currently unavailable";
        }
    }
}