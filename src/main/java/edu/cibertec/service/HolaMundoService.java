package edu.cibertec.service;

import org.springframework.stereotype.Service;

@Service("holaMundoService")
public class HolaMundoService {
    public String saludar(){
        return "Hola Mundo";
    }
}
