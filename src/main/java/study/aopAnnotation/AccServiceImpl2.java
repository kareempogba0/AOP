package study.aopAnnotation;

import org.springframework.stereotype.Service;

@Service
public class AccServiceImpl2 implements AccService {

    @Override
    public void withdraw() {
        System.out.println("withdraw from Acc Service impl 2");
    }

    @Override
    public void deposit() {
        System.out.println("deposit from Acc Service impl 2");
    }

    @Override
    public void willThrowException() throws Exception {
        throw new Exception("Exception from Acc Service impl 2");
    }
}
