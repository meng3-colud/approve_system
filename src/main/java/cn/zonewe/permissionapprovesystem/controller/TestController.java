package cn.zonewe.permissionapprovesystem.controller;

import cn.zonewe.permissionapprovesystem.mapper.UserMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "测试接口")
@RestController
@RequestMapping("/api/test")
public class TestController {
    private final UserMapper userMapper;

    public TestController(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    @Operation(summary = "按照姓名查询用户")
    @GetMapping("/user")
    public Object getUser(@RequestParam String name) {
        return userMapper.findByName(name);
    }
}
