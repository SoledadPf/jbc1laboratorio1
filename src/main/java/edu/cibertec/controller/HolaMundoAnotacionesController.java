package edu.cibertec.controller;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import edu.cibertec.config.AppConfig;
import edu.cibertec.entity.HolaMundo;
import edu.cibertec.service.HolaMundoService;

public class HolaMundoAnotacionesController {
    public static void main(String[] args) {

        System.out.println("Enunciado de Laboratorio N° 1 - Valery Massiel Poma Flores");

        //HolaMundo holaMundo1 = new HolaMundo("Juan");
        //HolaMundo holaMundo2 = new HolaMundo("Maria");
        //HolaMundo holaMundo3 = new HolaMundo();

        //System.out.println(holaMundo1.saludarConNombre());
        //System.out.println(holaMundo2.saludarConNombre());
        //System.out.println(holaMundo3.saludarConNombre());

        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        HolaMundo holaMundo1 = context.getBean("holaMundoConNombre", HolaMundo.class);
        HolaMundo holaMundo2 = context.getBean("holaMundoConNombre", HolaMundo.class);
        HolaMundo holaMundo3 = context.getBean("holaMundoConNombre", HolaMundo.class);

        System.out.println(holaMundo1.saludarConNombre());
        System.out.println(holaMundo2.saludarConNombre());
        System.out.println(holaMundo3.saludarConNombre());

        HolaMundoService holaMundoService = (HolaMundoService) context.getBean("holaMundoService");
        System.out.println(holaMundoService.saludar());

        //Listar los beans activos
        System.out.println("Lista de Beans:");
        String[] beans = context.getBeanDefinitionNames();
        for(String bean : beans){
            System.out.println("Bean: " + bean);
        }
    }
}
