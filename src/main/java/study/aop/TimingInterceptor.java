package study.aop;

import org.aopalliance.intercept.MethodInterceptor;
import org.aopalliance.intercept.MethodInvocation;

public class TimingInterceptor implements MethodInterceptor {
    @Override
    public Object invoke(MethodInvocation invocation) throws Throwable {
        long start = System.currentTimeMillis();
        System.out.println("START: " + invocation.getMethod().getName());
        try {
//            System.out.println("HERE");
            return invocation.proceed(); // <-- calls the real method!
        } finally {
            System.out.println("END: took " +
                    (System.currentTimeMillis() - start) + "ms");
        }
    }
}