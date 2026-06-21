package com.matias.proyecto;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@RequestScoped
@Named // nombre para esta clase, controlador
public class HelloBean {

    @Inject
    private GreetingService greetingService;

    private String name;
    private String greeting;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGreeting() {
        return greeting;
    }

    public void doGreeting(){
        String template = greetingService.getGreetingTemplate("es");
        // Rellenamos el '%s' con la variable name
        this.greeting = String.format(template, this.name);
    }
}
