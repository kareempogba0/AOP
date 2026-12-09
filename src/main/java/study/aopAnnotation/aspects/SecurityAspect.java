package study.aopAnnotation.aspects;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(1)
public class SecurityAspect {


    @Before("execution(* study.aopAnnotation.*.*(..))")
    public void logBefore(JoinPoint jp) {
        System.out.println("BEFORE from Security: " + jp.getSignature());
    }
}
