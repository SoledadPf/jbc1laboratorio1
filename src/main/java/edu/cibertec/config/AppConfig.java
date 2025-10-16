package edu.cibertec.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import edu.cibertec.entity.HolaMundo;

@Configuration
@ComponentScan(basePackages = "edu.cibertec")
public class AppConfig {

    @Bean
    public HolaMundo holaMundo() {
        return new HolaMundo();
    }

    @Bean
    public HolaMundo holaMundoConNombre() {
        return new HolaMundo("Juan");
    }
}
