package cn.zonewe.permissionapprovesystem.exception;

import cn.zonewe.permissionapprovesystem.common.CommonErrorCode;
import cn.zonewe.permissionapprovesystem.common.Result;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    // 1) 业务异常
    @ExceptionHandler(BizException.class)
    public Result<Void> handleBiz(BizException e) {
        return Result.fail(e.getCode(), e.getMessage());
    }

    // 2) 参数校验异常
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Result<Void> handleValid(MethodArgumentNotValidException e) {
        String msg = e.getBindingResult().getFieldErrors().isEmpty()
                ? CommonErrorCode.PARAM_INVALID.getMessage()
                : e.getBindingResult().getFieldErrors().get(0).getDefaultMessage();
        return Result.fail(CommonErrorCode.PARAM_INVALID.getCode(), msg);
    }

    // 3)没想到的异常
    @ExceptionHandler(Exception.class)
    public Result<Void> handleAny(Exception e) {
        return Result.fail(CommonErrorCode.SYSTEM_ERROR.getCode(), CommonErrorCode.SYSTEM_ERROR.getMessage());
    }
}
