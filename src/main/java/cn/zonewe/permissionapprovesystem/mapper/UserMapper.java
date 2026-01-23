package cn.zonewe.permissionapprovesystem.mapper;

import cn.zonewe.permissionapprovesystem.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface UserMapper {
    User findByName(@Param("name") String userName);
}
