package edu.cibertec.controller;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import edu.cibertec.entity.HolaMundo;

public class HolaMundoXmlController {
    public static void main(String[] args) {
        System.out.println("Enunciado de Laboratorio N° 1 - Valery Massiel Poma Flores");
        ApplicationContext context = new ClassPathXmlApplicationContext("AppConfig.xml");
        HolaMundo holaMundo = context.getBean("holaMundoXml", HolaMundo.class);
        System.out.println(holaMundo.saludar());
    }
}
