package com.example.fintech.aspect;

import com.example.fintech.annotation.RequiresOTP;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

    @Around("@annotation(requiresOTP)")
    public Object verifyOtp(
            ProceedingJoinPoint joinPoint,
            RequiresOTP requiresOTP
    ) throws Throwable {

        Object[] args =
                joinPoint.getArgs();

        String otp =
                (String) args[args.length - 1];

        if (otp == null || otp.trim().isEmpty()) {

            throw new RuntimeException(
                    "OTP không hợp lệ"
            );
        }

        return joinPoint.proceed();
    }
}