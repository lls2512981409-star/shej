package com.livestock.common.annotation;

import cn.hutool.json.JSONUtil;
import com.livestock.config.security.LoginUser;
import com.livestock.modules.system.entity.SysOperationLog;
import com.livestock.modules.system.mapper.SysOperationLogMapper;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.time.LocalDateTime;

@Slf4j
@Aspect
@Component
public class OperationLogAspect {

    @Resource
    private SysOperationLogMapper logMapper;

    @Around("@annotation(operationLog)")
    public Object around(ProceedingJoinPoint point, OperationLog operationLog) throws Throwable {
        SysOperationLog logEntity = new SysOperationLog();
        logEntity.setModule(operationLog.module());
        logEntity.setOperation(operationLog.operation());
        logEntity.setMethod(point.getSignature().getDeclaringTypeName() + "." + point.getSignature().getName());
        logEntity.setOperateTime(LocalDateTime.now());

        try {
            Object[] args = point.getArgs();
            String params = JSONUtil.toJsonStr(args);
            logEntity.setParams(params.length() > 2000 ? params.substring(0, 2000) : params);
        } catch (Exception ignored) {}

        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            if (auth != null && auth.getPrincipal() instanceof LoginUser) {
                LoginUser loginUser = (LoginUser) auth.getPrincipal();
                logEntity.setUserId(loginUser.getUserId());
                logEntity.setUsername(loginUser.getUsername());
            }
        } catch (Exception ignored) {}

        try {
            ServletRequestAttributes attrs = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
            if (attrs != null) {
                HttpServletRequest request = attrs.getRequest();
                logEntity.setIp(request.getRemoteAddr());
            }
        } catch (Exception ignored) {}

        try {
            Object result = point.proceed();
            logEntity.setResult("success");
            logMapper.insert(logEntity);
            return result;
        } catch (Throwable e) {
            logEntity.setResult("fail");
            logMapper.insert(logEntity);
            throw e;
        }
    }
}
