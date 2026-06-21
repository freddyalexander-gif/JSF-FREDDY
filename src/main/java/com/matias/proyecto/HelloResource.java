package com.matias.proyecto;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

@Path("Hello")
public class HelloResource {

    @Inject // inyecta la clase (implementa la clase)
    private GreetingService greetingService;
    @GET
    @Produces(MediaType.TEXT_PLAIN)

    public String sayHello(){
        return "Hello World";
    }

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    @Path("/{name}")
    public String doGreeting(@PathParam("name") String someValue, @QueryParam("language") String language){
        return String.format(greetingService.getGreetingTemplate(language), someValue);

    }

}
