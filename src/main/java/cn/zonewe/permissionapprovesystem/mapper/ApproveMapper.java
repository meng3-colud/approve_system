package cn.zonewe.permissionapprovesystem.mapper;

import cn.zonewe.permissionapprovesystem.entity.Approve;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ApproveMapper {
    @Insert("insert into approve(id, apply_id, result, reason, approve_time, approve_user_id) VALUES (#{id},#{applyId},#{result},#{reason},#{approveTime},#{approveUserId})")
    void insert(Approve approve);
}
