package cn.zonewe.permissionapprovesystem.service;

import cn.zonewe.permissionapprovesystem.common.CommonErrorCode;
import cn.zonewe.permissionapprovesystem.dto.ChangePasswordDto;
import cn.zonewe.permissionapprovesystem.dto.PageQueryDto;
import cn.zonewe.permissionapprovesystem.utils.CurrentUser;
import cn.zonewe.permissionapprovesystem.vo.PageResult;
import cn.zonewe.permissionapprovesystem.dto.CreateUserDto;
import cn.zonewe.permissionapprovesystem.dto.UpdateUserDto;
import cn.zonewe.permissionapprovesystem.entity.User;
import cn.zonewe.permissionapprovesystem.exception.BizException;
import cn.zonewe.permissionapprovesystem.mapper.UserMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.BeanUtils;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class UserServiceImpl implements UserService{
  private final UserMapper userMapper;
  private final DictService dictService;

    public UserServiceImpl(UserMapper userMapper, DictService dictService) {
        this.userMapper = userMapper;
        this.dictService = dictService;
    }

    public User createUser(CreateUserDto createUserDto){
    User user = new User();
    dictService.assertPerms(createUserDto.getPermCodes());
    BeanUtils.copyProperties(createUserDto,user);
    user.setCreateTime(LocalDateTime.now());
    user.setUpdateTime(LocalDateTime.now());
    List<String> operation = new ArrayList<>();
    operation.add("UPDATE");
    operation.add("RESET_PASSWORD");
    user.setOperationCodes(operation);
    user.setCreateUserId(CurrentUser.requireId());
    user.setUpdateUserId(CurrentUser.requireId());
    userMapper.insert(user);

    return user;
}

  @Override
  public User updateUser(Long userId, UpdateUserDto updateUserDto) {

   User exist = userMapper.findById(userId);
   if (exist == null) throw BizException.of(CommonErrorCode.USER_NOT_EXISTS);
   if (updateUserDto.getPermCodes() != null) {
    dictService.assertPerms(updateUserDto.getPermCodes());
}
   User user = new User();
   BeanUtils.copyProperties(updateUserDto,user);
   user.setUpdateTime(LocalDateTime.now());
   user.setUpdateUserId(CurrentUser.requireId());

   userMapper.update(userId,user);

   return userMapper.findById(userId);
  }

    @Override
    public void changePassword(ChangePasswordDto changePasswordDto) {
        if(userMapper.findById(changePasswordDto.getUserId()) == null) throw BizException.of(CommonErrorCode.USER_NOT_EXISTS);
        User user = new User();
        BeanUtils.copyProperties(changePasswordDto,user);
        user.setUpdateTime(LocalDateTime.now());
        user.setUpdateUserId(CurrentUser.requireId());

        userMapper.updatePassword(user);
    }

    @Override
    public PageResult<User> userpageQuery(PageQueryDto userPageQueryDto) {
        PageHelper.startPage(userPageQueryDto.getPage(), userPageQueryDto.getSize());
        List<User> list = userMapper.selectByKeyword(userPageQueryDto.getKeyword());
        PageInfo<User> info = new PageInfo<>(list);
        return PageResult.of(info.getTotal(),info.getPages(),info.getSize(),list);
    }
}
