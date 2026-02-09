package cn.zonewe.permissionapprovesystem.utils;

import cn.zonewe.permissionapprovesystem.common.SessionKeys;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.HashSet;
import java.util.List;

public class LoginContextInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        HttpSession session = request.getSession(false);
        if (session == null) return true;

        Object uidObj = session.getAttribute(SessionKeys.LOGIN_UID);
        Object permsObj = session.getAttribute(SessionKeys.LOGIN_PERMS);
        if (uidObj == null || permsObj == null) return true;

        Long uid = (uidObj instanceof Long) ? (Long) uidObj : Long.valueOf(uidObj.toString());

        @SuppressWarnings("unchecked")
        List<String> permsList = (List<String>) permsObj;

        CurrentUser.set(uid, new HashSet<>(permsList));
        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        CurrentUser.clear();
    }
}
