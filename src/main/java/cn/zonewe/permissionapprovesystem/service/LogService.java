package cn.zonewe.permissionapprovesystem.service;

import cn.zonewe.permissionapprovesystem.dto.LoginDto;
import cn.zonewe.permissionapprovesystem.entity.User;
import jakarta.servlet.http.HttpSession;

public interface LogService {
    User login(LoginDto loginDto, HttpSession session);
}
