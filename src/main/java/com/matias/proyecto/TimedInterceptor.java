package com.matias.proyecto;

import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

// Interceptor

@Interceptor
@Timed // el metodo getGreetingTemplate tmb lo tiene, asi se conectan automaticamente
public class TimedInterceptor {
    @AroundInvoke
    public Object TimeInvocation(InvocationContext ctx) throws Exception{
        // antes del metodo getGreetingTemplate
        long start = System.currentTimeMillis();
        Object result = ctx.proceed(); //
        // despues del metodo getGreetingTemplate
        // return result.toString() + " calculates in " + (System.currentTimeMillis() - start) + "ms";
        return "";
    }
}
