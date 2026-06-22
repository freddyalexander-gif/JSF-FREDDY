package com.freddy.proyecto;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;

/*
Esto es un bean de cdi, con logica de negocio (modelo)
 */

@ApplicationScoped // crea una copia de la clase y la mantiene viva todo el ciclo

public class GreetingService {


    @PostConstruct // Ejecuta esto luego de haber cargado la clase con todas sus inyecciones
    public void init(){

    }

    @Timed // obtener el tiempo a travez de un annotation y clase auxiliar
    public String getGreetingTemplate(String language){
        String result = "Hello %s";
        switch(language){
            // en %s se agrega el nombre de usuario
            case "fr" : result = "bonjour %s"; break;
            case "de" : result = "willkommen %s"; break;
            case "es" : result = "hola %s"; break;
        }
        return result;
    }
}
