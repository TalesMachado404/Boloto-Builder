package br.com.tales;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GeradorApplication {

    public static void main(String[] args) {
        // Este comando inicia o servidor embutido (Tomcat) http://localhost:8080
        SpringApplication.run(GeradorApplication.class, args);
    }
}