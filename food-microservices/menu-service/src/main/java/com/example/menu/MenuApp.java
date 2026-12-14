package com.example.menu;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@SpringBootApplication
public class MenuApp {
    public static void main(String[] args) {
        SpringApplication.run(MenuApp.class, args);
    }
}

@RestController
@RequestMapping("/menu")
class MenuController {
    private final Map<String, Double> menuPrices =
            new HashMap<>(Map.of("pizza", 120.0, "burger", 90.0));

    @GetMapping("/price")
    public ResponseEntity<Double> getPrice(@RequestParam String item) {
        Double price = menuPrices.get(item);
        if (price == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(price);
    }
}