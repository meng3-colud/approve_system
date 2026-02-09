package cn.zonewe.permissionapprovesystem.controller;

import cn.zonewe.permissionapprovesystem.dto.PageQueryDto;
import cn.zonewe.permissionapprovesystem.service.RequirePerm;
import cn.zonewe.permissionapprovesystem.vo.PageResult;
import cn.zonewe.permissionapprovesystem.vo.Result;
import cn.zonewe.permissionapprovesystem.dto.ChangePasswordDto;
import cn.zonewe.permissionapprovesystem.dto.CreateUserDto;
import cn.zonewe.permissionapprovesystem.dto.UpdateUserDto;
import cn.zonewe.permissionapprovesystem.entity.User;
import cn.zonewe.permissionapprovesystem.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@Tag(name = "用户有关接口")
@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @Operation(summary = "新增用户")
    @PostMapping
    @RequirePerm("USER_MANAGE")
    public Result<User> createUser(@RequestBody @Valid CreateUserDto createUserDto) {
        return Result.success(userService.createUser(createUserDto));
    }

    @Operation(summary = "修改（更新）用户")
    @PostMapping("/{userId}")
    @RequirePerm("USER_MANAGE")
    public Result<User> updateUser(@PathVariable Long userId, @RequestBody @Valid UpdateUserDto updateUserDto) {
        User result = userService.updateUser(userId,updateUserDto);
        return Result.success(result);
    }

    @Operation(summary = "重置密码")
    @PostMapping("/password")
    @RequirePerm("USER_MANAGE")
    public Result changePassword(@RequestBody ChangePasswordDto changePasswordDto) {
        userService.changePassword(changePasswordDto);
        return Result.success(null);
    }

     @Operation(summary = "分页")
     @GetMapping
     @RequirePerm("USER_MANAGE")
    public Result<PageResult<User>> UserpageQuery(PageQueryDto userPageQueryDto) {
        PageResult<User> pageResult= userService.userpageQuery(userPageQueryDto);
        return Result.success(pageResult);
     }
}