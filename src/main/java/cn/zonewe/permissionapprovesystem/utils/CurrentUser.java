package cn.zonewe.permissionapprovesystem.utils;


import cn.zonewe.permissionapprovesystem.exception.BizException;

import java.util.Set;

import static cn.zonewe.permissionapprovesystem.common.CommonErrorCode.UNAUTHORIZED;

public final class CurrentUser {
    private CurrentUser(){}

    private static final ThreadLocal<Long> UID = new ThreadLocal<>();
    private static final ThreadLocal<Set<String>> PERMS = new ThreadLocal<>();

    public static void set(Long uid, Set<String> perms) {
        UID.set(uid);
        PERMS.set(perms);
    }

    public static Long requireId() {
        Long uid = UID.get();
        if (uid == null) throw new BizException(UNAUTHORIZED);
        return uid;
    }

    public static boolean has(String perm) {
        Set<String> p = PERMS.get();
        return p != null && p.contains(perm);
    }

    public static void clear() {
        UID.remove();
        PERMS.remove();
    }
}
