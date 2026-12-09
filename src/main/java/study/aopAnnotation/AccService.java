package study.aopAnnotation;

import org.springframework.stereotype.Service;

@Service
public interface AccService {
    void withdraw();
    void deposit();
    void willThrowException() throws Exception;
}
