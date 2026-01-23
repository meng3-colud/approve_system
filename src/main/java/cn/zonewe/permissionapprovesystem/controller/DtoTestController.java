package cn.zonewe.permissionapprovesystem.controller;

import cn.zonewe.permissionapprovesystem.common.Result;
import cn.zonewe.permissionapprovesystem.dto.UserDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@Tag(name = "dto校验测试接口")
@RestController
@RequestMapping("/api/test")
public class DtoTestController {

    @Operation(summary = "检测dto异常")
    @PostMapping("/dto")
    public Result<UserDto> test(@RequestBody @Valid UserDto req) {
        return Result.success(req);
    }
}
