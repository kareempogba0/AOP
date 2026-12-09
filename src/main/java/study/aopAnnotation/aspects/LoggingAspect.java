package study.aopAnnotation.aspects;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    @Before("execution(* study.aopAnnotation.*.*(..))")
    public void logBefore(JoinPoint jp) {
        System.out.println("BEFORE: " + jp.getSignature());
    }
//
//    @After("execution(* study.aopAnnotation.*.*(..))")
//    public void logAfter(JoinPoint jp) {
//        System.out.println("AFTER (always runs): " + jp.getSignature());
//    }

//    @AfterReturning(
//            pointcut = "execution(* study.aopAnnotation.*.*(..))",
//            returning = "result"
//    )
//    public void logSuccess(JoinPoint jp, Object result) {
//        System.out.println("SUCCESS: " + jp.getSignature() + " returned " +
//                result);
//    }
//
//    @AfterThrowing(
//            pointcut = "execution(* study.aopAnnotation.*.*(..))",
//            throwing = "ex"
//    )
//    public void logFailure(JoinPoint jp, Exception ex) {
//        System.out.println("ERROR in " + jp.getSignature() + ": " +
//                ex.getMessage());
//    }

//    @Around("execution(* study.aopAnnotation.*.*(..))")
//    public Object logAround(ProceedingJoinPoint pjp) throws Throwable {
//        long start = System.currentTimeMillis();
//        System.out.println("START: " + pjp.getSignature());
//        Object result = pjp.proceed(); // <-- actually calls the real method!
//        System.out.println("END: " + pjp.getSignature() +
//                " took " + (System.currentTimeMillis() - start) + "ms");
//        return result;
//    }

}
