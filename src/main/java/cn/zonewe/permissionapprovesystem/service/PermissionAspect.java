package cn.zonewe.permissionapprovesystem.service;

import cn.zonewe.permissionapprovesystem.exception.BizException;
import cn.zonewe.permissionapprovesystem.utils.CurrentUser;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.util.Arrays;

import static cn.zonewe.permissionapprovesystem.common.CommonErrorCode.FORBIDDEN;

@Aspect
@Component
public class PermissionAspect {
    @Around("@annotation(rp)")
    public Object around(ProceedingJoinPoint pjp, RequirePerm rp) throws Throwable {
        CurrentUser.requireId();

        boolean ok;
        if (rp.any()) {
            ok = Arrays.stream(rp.value()).anyMatch(CurrentUser::has);
        } else {
            ok = Arrays.stream(rp.value()).allMatch(CurrentUser::has);
        }

        if (!ok) throw new BizException(FORBIDDEN);
        return pjp.proceed();
    }
}
