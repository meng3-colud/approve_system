package cn.zonewe.permissionapprovesystem.exception;

import cn.zonewe.permissionapprovesystem.common.CommonErrorCode;
import lombok.Getter;

@Getter
public class BizException extends RuntimeException  {
    private final int code;

    public BizException(CommonErrorCode ec) {
        super(ec.getMessage());
        this.code = ec.getCode();
    }

    public BizException(CommonErrorCode ec, String overrideMessage) {
        super(overrideMessage);
        this.code = ec.getCode();
    }

    public static BizException of(CommonErrorCode ec) {
        return new BizException(ec);
    }
}
