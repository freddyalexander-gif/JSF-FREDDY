package com.freddy.proyecto;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

// @Named expone esta clase para que la Vista (.xhtml) la pueda leer
@Named
// @RequestScoped indica que esta clase nace al darle click al botón y muere al terminar de responder
@RequestScoped
public class PersonEditBean {

    private String name;
    private Integer age; // Usamos Integer para demostrar la conversión automática a String de JSF

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    private String gender;
}