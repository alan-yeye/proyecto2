package com.example1.rpograma.de.java;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HolaMundoController {

    @GetMapping("/")
    public String hola() {
        return "¡Hola Mundo desde el navegador con Spring Boot! 🚀";
    }
}
