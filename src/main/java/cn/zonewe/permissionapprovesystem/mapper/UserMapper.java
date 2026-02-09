package cn.zonewe.permissionapprovesystem.mapper;

import cn.zonewe.permissionapprovesystem.entity.User;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserMapper {
    @Insert("""
            insert into user(name, user_name, password, perm_codes, operation_codes, create_time, update_time, create_user_id, update_user_id) values (
          #{name},#{userName},#{password},
          #{permCodes,typeHandler = cn.zonewe.permissionapprovesystem.mybatis.StringListJsonTypeHandler},#{operationCodes,typeHandler = cn.zonewe.permissionapprovesystem.mybatis.StringListJsonTypeHandler},#{createTime}, #{updateTime},#{createUserId},#{updateUserId})
        """)
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(User user);

    User findById(Long userId);

    User findByUsernameAndPassword(String userName , String password);

    void update(@Param("userId") Long userId,@Param("updateUser") User updateUser);

    @Update("update user set password = #{user.password} , update_time = NOW() where id = #{user.id}")
    void updatePassword(User user);

    List<User> selectByKeyword(@Param("keyword") String keyword);
}
