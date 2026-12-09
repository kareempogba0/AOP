package study.aop;

import org.springframework.aop.ThrowsAdvice;

import java.lang.reflect.Method;

public class LoggingThrowsAdvice implements ThrowsAdvice {
    // Simplest form: just the exception
    public void afterThrowing(Exception ex) {
        System.out.println("ERROR: " + ex.getMessage());
    }
    // Or the detailed form, if you need method/args/target too:
    public void afterThrowing(Method method, Object[] args, Object target,
                              IllegalStateException ex) {
        if(method.getName().equals("reserveStock"))
            System.out.println("ERROR in " + method.getName() + ": " +
                ex.getMessage());
    }
}