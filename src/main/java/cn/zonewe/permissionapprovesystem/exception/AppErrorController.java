package cn.zonewe.permissionapprovesystem.exception;

import cn.zonewe.permissionapprovesystem.common.CommonErrorCode;
import cn.zonewe.permissionapprovesystem.common.Result;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.boot.webmvc.error.ErrorController;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AppErrorController implements ErrorController {

    @RequestMapping("/error")
    public Result<Void> error(HttpServletRequest request) {
        Object statusObj = request.getAttribute("jakarta.servlet.error.status_code");
        int status = statusObj instanceof Integer ? (Integer) statusObj : 500;

        if (status == HttpStatus.NOT_FOUND.value()) {
            return Result.fail(CommonErrorCode.NOT_FOUND.code(), CommonErrorCode.NOT_FOUND.message());
        }
        if (status == HttpStatus.METHOD_NOT_ALLOWED.value()) {
            return Result.fail(40500, "请求方法不支持");
        }

        // 其他错误统一当系统错误
        return Result.fail(CommonErrorCode.SYSTEM_ERROR.code(), CommonErrorCode.SYSTEM_ERROR.message());
    }
}
