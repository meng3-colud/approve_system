package cn.zonewe.permissionapprovesystem.mapper;

import cn.zonewe.permissionapprovesystem.dto.ApproveDto;
import cn.zonewe.permissionapprovesystem.entity.Apply;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface ApplyMapper {
    @Insert("""
insert into apply(apply_user_id, name, type, reason, status, start_time, end_time, module_codes, operation_codes, apply_time) values (#{applyUserId},#{name},#{type},#{reason},#{status},#{startTime},#{endTime},#{moduleCodes, typeHandler=cn.zonewe.permissionapprovesystem.mybatis.StringListJsonTypeHandler},#{operationCodes, typeHandler=cn.zonewe.permissionapprovesystem.mybatis.StringListJsonTypeHandler},#{applyTime})""")
    void createApply(Apply apply);
    void updateApply(@Param("applyId") Long applyId, @Param("apply") Apply apply);

    Apply findById(Long applyId);

    List<Apply> selectByKeyword(@Param("keyword") String keyword);

    List<Apply> selectByKeywordInRecords(@Param("keyword") String keyword);

    List<Apply> selectByKeywordInMine(@Param("keyword") String keyword, @Param("id")Long id);

    void approve(@Param("applyId") Long applyId, @Param("approveDto") ApproveDto approveDto,@Param("operationCodes") List<String> operationCodes);

    @Delete("delete from apply where id = #{applyId} and status = 'pending'")
    void deleteApply(Long applyId);
}
