package study.aopAnnotation;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import study.aopAnnotation.annotations.Cacheable;

@Service
public class OrderService {

    private final OrderService self;

    public OrderService(@Lazy OrderService self) {
        this.self = self;
    }

    @Cacheable
    public String getOrder(String id) {
        System.out.println("get order with id: " + id);
        return "Processed-" + id;
    }

    public String processOrder(String id) {
        System.out.println("process order method");
        return self.getOrder(id);
    }
}