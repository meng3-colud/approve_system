package cn.zonewe.permissionapprovesystem.service;

import cn.zonewe.permissionapprovesystem.dto.ChangePasswordDto;
import cn.zonewe.permissionapprovesystem.dto.PageQueryDto;
import cn.zonewe.permissionapprovesystem.vo.PageResult;
import cn.zonewe.permissionapprovesystem.dto.CreateUserDto;
import cn.zonewe.permissionapprovesystem.dto.UpdateUserDto;
import cn.zonewe.permissionapprovesystem.entity.User;
import jakarta.validation.Valid;


public interface UserService {
    User createUser(CreateUserDto createUserDto);

    User updateUser(Long userId, @Valid UpdateUserDto updateUserDto);

    void changePassword(ChangePasswordDto changePasswordDto);

    PageResult<User> userpageQuery(PageQueryDto userPageQueryDto);
}
