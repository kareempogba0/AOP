package study;

import org.springframework.aop.Advisor;
import org.springframework.aop.framework.ProxyFactory;
import org.springframework.aop.support.*;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import study.aop.*;
import study.aopAnnotation.AccService;
import study.aopAnnotation.OrderService;
import study.d_jdk.*;

import java.lang.reflect.Proxy;

public class Main {
    public static void main(String[] args) {
//        NotificationService real = new NotificationServiceImpl();
//        NotificationService proxy = (NotificationService) Proxy.newProxyInstance(
//                NotificationService.class.getClassLoader(),
//                new Class[]{NotificationService.class},
//                new LoggingHandler(real)
//        );
//        proxy.sendEmail("kareem", "hello email"); // goes through LoggingHandler first!
//        System.out.println("------------------------------");
//        proxy.sendSms("kareem", "hello sms");


//        var context = new AnnotationConfigApplicationContext(AppConfig.class);
//        AccService accService = context.getBean("accountService", AccService.class);

//        ProxyFactory factory = new ProxyFactory(new InventoryServiceImpl());
//        factory.addInterface(InventoryService.class);
//
//        NameMatchMethodPointcut pointcut = new NameMatchMethodPointcut();
//        pointcut.setMappedName("reserveStock");
//
//        Advisor beforeReserveOnly = new DefaultPointcutAdvisor(pointcut, new LoggingBeforeAdvice());
//
//        factory.addAdvice(new TimingInterceptor());
//        factory.addAdvice(new LoggingBeforeAdvice());
////        factory.addAdvisor(beforeReserveOnly);
//        factory.addAdvice(new LoggingAfterReturningAdvice());
//        factory.addAdvice(new LoggingThrowsAdvice());
//
//        InventoryService proxy = (InventoryService) factory.getProxy();
//
//        System.out.println("--- 1. checkStock (success) ---");
//        int stock = proxy.checkStock("SKU-100");
//        System.out.println("Caller received: " + stock);
//
//        System.out.println("\n--- 2. reserveStock (success) ---");
//        proxy.reserveStock("SKU-100", 10);
//
//        System.out.println("\n--- 3. reserveStock (exception) ---");
//        try {
//            proxy.reserveStock("SKU-100", 250);
//        } catch (IllegalStateException ex) {
//            System.out.println("Caller caught: " + ex.getMessage());
//        }

        //Annotations Day

        try (var context = new AnnotationConfigApplicationContext(AppConfig.class)) {
            AccService acc = context.getBean(AccService.class);
            System.out.println(acc.getClass());
            acc.withdraw();

             System.out.println("-------------------------------------");
//            OrderService orderService = context.getBean(OrderService.class);
//            System.out.println(orderService.getClass());
//            orderService.processOrder("101");
//            System.out.println("-------------------------------------");
//            orderService.processOrder("101");
        }
    }
}