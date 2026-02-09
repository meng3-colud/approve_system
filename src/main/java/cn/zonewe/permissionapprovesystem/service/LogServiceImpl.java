package cn.zonewe.permissionapprovesystem.service;

import cn.zonewe.permissionapprovesystem.common.SessionKeys;
import cn.zonewe.permissionapprovesystem.dto.LoginDto;
import cn.zonewe.permissionapprovesystem.entity.User;
import cn.zonewe.permissionapprovesystem.exception.BizException;
import cn.zonewe.permissionapprovesystem.mapper.UserMapper;
import jakarta.servlet.http.HttpSession;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.stereotype.Service;


import java.util.List;

import static cn.zonewe.permissionapprovesystem.common.CommonErrorCode.PARAM_INVALID;

@Service
public class LogServiceImpl  implements LogService {

    private final UserMapper userMapper;
    LogServiceImpl(UserMapper userMapper) {
        this.userMapper = userMapper;
    }
    @Override
    public User login(LoginDto loginDto, HttpSession session) {
        User user = userMapper.findByUsernameAndPassword(loginDto.getUserName(), loginDto.getPassword());
        if (user == null) throw BizException.of(PARAM_INVALID);

        session.setAttribute(SessionKeys.LOGIN_UID, user.getId());
        session.setAttribute(SessionKeys.LOGIN_PERMS, user.getPermCodes() == null ? List.of() : user.getPermCodes());

        SecurityContext context = SecurityContextHolder.createEmptyContext();
        Authentication auth = new UsernamePasswordAuthenticationToken(user.getId(), null, List.of());
        context.setAuthentication(auth);
        session.setAttribute(HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY, context);
        return user;
    }

}
