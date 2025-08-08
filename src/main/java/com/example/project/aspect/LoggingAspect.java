package com.example.project.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {
    
    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);
    
    /**
     * @Before aspect - logs method entry with parameters
     * Applies to all service methods
     */
    @Before("execution(* com.example.project.service.*.*(..))")
    public void logBeforeMethodExecution(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        String className = joinPoint.getTarget().getClass().getSimpleName();
        Object[] args = joinPoint.getArgs();
        
        logger.info("🟢 [BEFORE] Entering method: {}.{}() with arguments: {}", 
                   className, methodName, Arrays.toString(args));
    }
    
    /**
     * @AfterReturning aspect - logs successful method completion
     * Applies to all service methods
     */
    @AfterReturning(pointcut = "execution(* com.example.project.service.*.*(..))", 
                    returning = "result")
    public void logAfterMethodSuccess(JoinPoint joinPoint, Object result) {
        String methodName = joinPoint.getSignature().getName();
        String className = joinPoint.getTarget().getClass().getSimpleName();
        
        logger.info("✅ [AFTER] Method {}.{}() completed successfully. Return value: {}", 
                   className, methodName, result);
    }
    
    /**
     * @AfterThrowing aspect - logs method exceptions
     * Applies to all service methods
     */
    @AfterThrowing(pointcut = "execution(* com.example.project.service.*.*(..))", 
                   throwing = "exception")
    public void logAfterMethodException(JoinPoint joinPoint, Throwable exception) {
        String methodName = joinPoint.getSignature().getName();
        String className = joinPoint.getTarget().getClass().getSimpleName();
        
        logger.error("❌ [EXCEPTION] Method {}.{}() threw exception: {} - {}", 
                    className, methodName, exception.getClass().getSimpleName(), exception.getMessage());
    }
    
    /**
     * @Before aspect - logs controller method entry
     * Applies to all REST controller methods
     */
    @Before("execution(* com.example.project.controller.*.*(..))")
    public void logBeforeControllerMethod(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        String className = joinPoint.getTarget().getClass().getSimpleName();
        Object[] args = joinPoint.getArgs();
        
        logger.info("🌐 [CONTROLLER] API call: {}.{}() with parameters: {}", 
                   className, methodName, Arrays.toString(args));
    }
    
    /**
     * @AfterReturning aspect - logs controller method completion
     * Applies to all REST controller methods
     */
    @AfterReturning(pointcut = "execution(* com.example.project.controller.*.*(..))", 
                    returning = "result")
    public void logAfterControllerMethod(JoinPoint joinPoint, Object result) {
        String methodName = joinPoint.getSignature().getName();
        String className = joinPoint.getTarget().getClass().getSimpleName();
        
        logger.info("📤 [RESPONSE] API {}.{}() returned: {}", 
                   className, methodName, result);
    }
    
    /**
     * @Before aspect - logs repository method entry
     * Applies to all repository methods
     */
    @Before("execution(* com.example.project.repository.*.*(..))")
    public void logBeforeRepositoryMethod(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        String className = joinPoint.getTarget().getClass().getSimpleName();
        Object[] args = joinPoint.getArgs();
        
        logger.debug("🗄️ [REPOSITORY] Database operation: {}.{}() with parameters: {}", 
                    className, methodName, Arrays.toString(args));
    }
    
    /**
     * @AfterReturning aspect - logs repository method completion
     * Applies to all repository methods
     */
    @AfterReturning(pointcut = "execution(* com.example.project.repository.*.*(..))", 
                    returning = "result")
    public void logAfterRepositoryMethod(JoinPoint joinPoint, Object result) {
        String methodName = joinPoint.getSignature().getName();
        String className = joinPoint.getTarget().getClass().getSimpleName();
        
        logger.debug("💾 [DATABASE] Repository {}.{}() returned: {}", 
                    className, methodName, result);
    }
} 