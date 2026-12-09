package study;

import org.aopalliance.aop.Advice;
import org.aopalliance.intercept.MethodInterceptor;
import org.springframework.aop.Advisor;
import org.springframework.aop.AfterReturningAdvice;
import org.springframework.aop.MethodBeforeAdvice;
import org.springframework.aop.ThrowsAdvice;
import org.springframework.aop.framework.ProxyFactoryBean;
import org.springframework.aop.support.DefaultPointcutAdvisor;
import org.springframework.aop.support.NameMatchMethodPointcut;
import org.springframework.context.annotation.*;
import study.aop.*;
import study.aopAnnotation.AccService;

@Configuration
@EnableAspectJAutoProxy
@ComponentScan(basePackages = {"study.aop", "study.aopAnnotation"}, basePackageClasses = Main.class)
public class AppConfig {


//    @Bean
//    public InventoryServiceImpl accountServiceTarget() {
//        return new InventoryServiceImpl();
//    }
//
//    @Bean
//    public MethodBeforeAdvice loggingBeforeAdvice() {
//        return new LoggingBeforeAdvice();
//    }
//
//    @Bean
//    public Advice loggingBeforeAdviser() {
//        NameMatchMethodPointcut pointcut = new NameMatchMethodPointcut();
//        pointcut.setMappedName("reserveStock"); // only applies to withdraw()
//        Advisor advisor = new DefaultPointcutAdvisor(pointcut, new
//                LoggingBeforeAdvice());
//
//        return advisor.getAdvice();
//    }
//
//    @Bean
//    public AfterReturningAdvice loggingAfterAdvice() {
//        return new LoggingAfterReturningAdvice();
//    }
//
//    @Bean
//    public MethodInterceptor timingInterceptor() {
//        return new TimingInterceptor();
//    }
//
//    @Bean
//    public ThrowsAdvice throwsAdvice() {
//        return new LoggingThrowsAdvice();
//    }
//
//    @Bean
//    public ProxyFactoryBean accountService() {
//        ProxyFactoryBean factory = new ProxyFactoryBean();
//        factory.setTarget(accountServiceTarget());
//        factory.setInterceptorNames(
//                "loggingAfterAdvice",
//                "loggingBeforeAdvice",
////                "loggingBeforeAdviser",
//
//                "timingInterceptor",
//                "throwsAdvice"
//        );
//        return factory;
//    }
}