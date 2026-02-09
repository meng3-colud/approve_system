package cn.zonewe.permissionapprovesystem.service;

import java.lang.annotation.*;

@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface RequirePerm {
    String[] value();
    boolean any() default true;
}
