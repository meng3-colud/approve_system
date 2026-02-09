package cn.zonewe.permissionapprovesystem.controller;

import cn.zonewe.permissionapprovesystem.dto.LoginDto;
import cn.zonewe.permissionapprovesystem.entity.User;
import cn.zonewe.permissionapprovesystem.service.LogService;
import cn.zonewe.permissionapprovesystem.vo.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@Tag(name = "登录有关接口")
@RestController
@RequestMapping("/api/auth")
public class LoginController {
    private final LogService logService;

    LoginController(LogService logService){
        this.logService = logService;
    }

    @Operation(summary = "登录")
    @PostMapping("/login")
    public Result<User> login(@RequestBody LoginDto loginDto, HttpSession session) {
        return Result.success(logService.login(loginDto,session));
    }

    @Operation(summary = "登出")
    @PostMapping("/logout")
    public Result logout(HttpSession session) {
        session.invalidate();
        SecurityContextHolder.clearContext();
        return Result.success(null);
    }
}
