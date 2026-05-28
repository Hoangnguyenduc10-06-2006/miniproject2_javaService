package com.example.library.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.Arrays;


@Slf4j
@Aspect
@Component
public class BookServiceAspect {

    private static final String POINTCUT = "execution(* com.example.library.service.*.*(..))";

    @Before(POINTCUT)
    public void logBefore(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().toShortString();
        Object[] args     = joinPoint.getArgs();

        log.info("[AOP][BEFORE] Gọi method: {} | Tham số: {}",
                methodName, Arrays.toString(args));
    }


    @AfterReturning(pointcut = POINTCUT, returning = "result")
    public void logAfterReturning(JoinPoint joinPoint, Object result) {
        String methodName = joinPoint.getSignature().toShortString();

        log.info("[AOP][AFTER_RETURNING] Method: {} | Kết quả: {}",
                methodName, result);
    }

    @AfterThrowing(pointcut = POINTCUT, throwing = "ex")
    public void logAfterThrowing(JoinPoint joinPoint, Throwable ex) {
        String methodName = joinPoint.getSignature().toShortString();

        log.error("[AOP][AFTER_THROWING] Method: {} | Lỗi: {} | Message: {}",
                methodName, ex.getClass().getSimpleName(), ex.getMessage());
    }
}
