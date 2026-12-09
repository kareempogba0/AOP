package study.aopAnnotation;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Primary
public class AccServiceImpl1 implements AccService {

    @Override
    public void withdraw() {
        System.out.println("withdraw from Acc Service impl 1");
    }

    @Override
    public void deposit() {
        System.out.println("deposit from Acc Service impl 1");
    }

    @Override
    public void willThrowException() throws Exception {
        throw new Exception("Exception from Acc Service impl 1");
    }
}
