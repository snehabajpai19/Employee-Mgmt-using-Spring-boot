package com.sneha.mvc_crud.aspect;

import java.util.logging.Logger;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class DemoLoggingAspect {
	
	private Logger myLogger=Logger.getLogger(getClass().getName());
	
	@Pointcut("(execution(* com.sneha.mvc_crud.controller.*.*(..)))")
	private void aspectController(){}
	
	@Pointcut("(execution(* com.sneha.mvc_crud.service.*.*(..)))")
	private void aspectService(){}
	
	@Pointcut("(execution(* com.sneha.mvc_crud.dao.*.*(..)))")
	private void aspectDao(){}
	
	@Pointcut("(execution(* com.sneha.mvc_crud.controller.*.*(..)) || execution(* com.sneha.mvc_crud.service.*.*(..)) || execution(* com.sneha.mvc_crud.dao.*.*(..)) )")
	private void aspectCombo(){}
	
	@Before("aspectCombo()")
	public void runBeforeMethod(JoinPoint jp) {
		System.out.println("====> Running @Before Aspect");
		myLogger.info("Method Name: "+jp.getSignature().toShortString());
		Object[] argsObjects=jp.getArgs();
		System.out.println("Method Parameters: ");
		for(Object arg:argsObjects) {
			System.out.println(arg);
			
		}
		
		}
	
	@AfterReturning(pointcut = "aspectCombo()",
			returning = "result")
	public void runAfterMethod(JoinPoint jp, Object result) {
		System.out.println("====> Running @AfterReturning Aspect");
		myLogger.info("Method Name: "+jp.getSignature().toShortString());
		myLogger.info("Method Return: "+result);

	}
}
	
	
	


