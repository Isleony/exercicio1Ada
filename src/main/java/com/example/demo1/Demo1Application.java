package com.example.demo1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// A anotação @SpringBootApplication combina várias outras, como
// @Configuration, @EnableAutoConfiguration e @ComponentScan.
// Ela é essencial para iniciar a aplicação.
@SpringBootApplication
public class Demo1Application {

    // Este é o método principal (main) que o Java usa para iniciar o programa.
    public static void main(String[] args) {
        // O método 'run' inicia o servidor embutido (Tomcat)
        // e configura todo o Spring.
        SpringApplication.run(Demo1Application.class, args);
    }

}