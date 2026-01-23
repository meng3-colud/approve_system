package cn.zonewe.permissionapprovesystem.common;

import lombok.Getter;

@Getter
public enum CommonErrorCode implements ErrorCode {

    SUCCESS(0, "success"),

    // 4xx 参数/权限类
    PARAM_INVALID(40001, "参数错误"),
    NOT_FOUND(40400, "接口不存在"),
    UNAUTHORIZED(40100, "未登录"),
    FORBIDDEN(40300, "无权限"),

    // 业务类
    APPLY_ALREADY_HANDLED(40901, "申请已处理，不能重复审批"),
    USER_NOT_EXISTS(40401, "用户不存在"),

    // 5xx 系统类
    SYSTEM_ERROR(50000, "服务器错误");

    private final int code;
    private final String message;

    CommonErrorCode(int code, String message) {
        this.code = code;
        this.message = message;
    }

    @Override public int code() { return code; }
    @Override public String message() { return message; }
}

