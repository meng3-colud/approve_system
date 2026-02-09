package cn.zonewe.permissionapprovesystem.service;

import cn.zonewe.permissionapprovesystem.dto.ApproveDto;
import cn.zonewe.permissionapprovesystem.dto.CreateApplyDto;
import cn.zonewe.permissionapprovesystem.dto.PageQueryDto;
import cn.zonewe.permissionapprovesystem.dto.UpdateApplyDto;
import cn.zonewe.permissionapprovesystem.entity.Apply;
import cn.zonewe.permissionapprovesystem.vo.PageResult;
import jakarta.servlet.http.HttpServletResponse;

public interface ApplyService {

    Apply createApply(CreateApplyDto createApplyDto);


    Apply updateApply(Long  applyId, UpdateApplyDto updateApplyDto);

    PageResult<Apply> pageQuery(PageQueryDto applyPageQueryDto);

    PageResult<Apply> pageQueryInRecords(PageQueryDto pageQueryDto);

    PageResult<Apply> pageQueryInMine(PageQueryDto pageQueryDto);

    void approve(Long applyId, ApproveDto approveDto);

    void deleteApply(Long applyId);


}
