package cn.zonewe.permissionapprovesystem.service;

import cn.zonewe.permissionapprovesystem.common.CommonErrorCode;
import cn.zonewe.permissionapprovesystem.dto.ApproveDto;
import cn.zonewe.permissionapprovesystem.dto.CreateApplyDto;
import cn.zonewe.permissionapprovesystem.dto.PageQueryDto;
import cn.zonewe.permissionapprovesystem.dto.UpdateApplyDto;
import cn.zonewe.permissionapprovesystem.entity.Apply;
import cn.zonewe.permissionapprovesystem.entity.Approve;
import cn.zonewe.permissionapprovesystem.exception.BizException;
import cn.zonewe.permissionapprovesystem.mapper.ApplyMapper;
import cn.zonewe.permissionapprovesystem.mapper.ApproveMapper;
import cn.zonewe.permissionapprovesystem.mapper.UserMapper;
import cn.zonewe.permissionapprovesystem.utils.CurrentUser;
import cn.zonewe.permissionapprovesystem.vo.PageResult;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.BeanUtils;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

import static cn.zonewe.permissionapprovesystem.common.CommonErrorCode.PARAM_INVALID;

@Service
public class ApplyServiceImpl implements ApplyService{
    private final  ApplyMapper applyMapper;
    private final DictService dictService;
    private final ApproveMapper approveMapper;
    private final ApplyOperationCalculator applyOperationCalculator;

    ApplyServiceImpl(ApplyMapper applyMapper, DictService dictService, ApproveMapper approveMapper,ApplyOperationCalculator applyOperationCalculator) {
        this.applyMapper = applyMapper;
        this.dictService = dictService;
        this.approveMapper = approveMapper;
        this.applyOperationCalculator = applyOperationCalculator;
    }

    @Override
    public Apply createApply(CreateApplyDto createApplyDto) {
        String license = "sadbiuqwaknqasjknbebjfkasl";
        Apply apply = new Apply();
      dictService.assertApplyType(createApplyDto.getType());
      dictService.assertModules(createApplyDto.getModuleCodes());
      BeanUtils.copyProperties(createApplyDto, apply);
      apply.setApplyUserId(CurrentUser.requireId());
      apply.setApplyTime(LocalDateTime.now());
      apply.setStatus("pending");
      apply.setLicense(license);
      apply.setOperationCodes(applyOperationCalculator.calc(apply));
      applyMapper.createApply(apply);

      return apply;
    }

    @Override
    public Apply updateApply(Long applyId, UpdateApplyDto updateApplyDto) {
        Apply apply = applyMapper.findById(applyId);
        if (apply == null) {
            throw new BizException(CommonErrorCode.NOT_FOUND);
        }

        if (!"pending".equals(apply.getStatus())) {
            throw new BizException(PARAM_INVALID);
        }
        dictService.assertApplyType(updateApplyDto.getType());
        dictService.assertModules(updateApplyDto.getModuleCodes());
        BeanUtils.copyProperties(updateApplyDto, apply);
        apply.setOperationCodes(applyOperationCalculator.calc(apply));
        applyMapper.updateApply(applyId,apply);

        return applyMapper.findById(applyId);
    }

    @Override
    public PageResult<Apply> pageQuery(PageQueryDto applyPageQueryDto) {
        PageHelper.startPage(applyPageQueryDto.getPage(), applyPageQueryDto.getSize());
        List<Apply> list = applyMapper.selectByKeyword(applyPageQueryDto.getKeyword());
        PageInfo<Apply> info = new PageInfo<>(list);
        return PageResult.of(info.getTotal(),info.getPages(),info.getSize(),list);
    }

    @Override
    public PageResult<Apply> pageQueryInRecords(PageQueryDto pageQueryDto) {
        PageHelper.startPage(pageQueryDto.getPage(), pageQueryDto.getSize());
        List<Apply> list = applyMapper.selectByKeywordInRecords(pageQueryDto.getKeyword());
        PageInfo<Apply> info = new PageInfo<>(list);
        return PageResult.of(info.getTotal(),info.getPages(),info.getSize(),list);
    }

    @Override
    public PageResult<Apply> pageQueryInMine(PageQueryDto pageQueryDto) {
        PageHelper.startPage(pageQueryDto.getPage(), pageQueryDto.getSize());
        List<Apply> list = applyMapper.selectByKeywordInMine(pageQueryDto.getKeyword(),CurrentUser.requireId() );
        PageInfo<Apply> info = new PageInfo<>(list);
        return PageResult.of(info.getTotal(),info.getPages(),info.getSize(),list);
    }

    @Override
    public void approve(Long applyId, ApproveDto approveDto) {
        dictService.assertApplyStatus(approveDto.getResult());
        Apply apply = applyMapper.findById(applyId);

        apply.setType(approveDto.getResult());
        List<String> newOperation = applyOperationCalculator.calc(apply);
        if ("rejected".equals(approveDto.getResult()) && (approveDto.getReason() == null || approveDto.getReason().trim().isEmpty())) {
            throw new BizException(PARAM_INVALID);
        }
        applyMapper.approve(applyId, approveDto, newOperation);

        //写入审批记录表
        Approve approve = new Approve();
        BeanUtils.copyProperties(approveDto, approve);
        approve.setApplyId(applyId);
        approve.setApproveUserId(CurrentUser.requireId());
        approve.setApproveTime(LocalDateTime.now());
        approveMapper.insert(approve);
    }

    @Override
    public void deleteApply(Long applyId) {
       Apply apply = applyMapper.findById(applyId);

        if (!CurrentUser.requireId().equals(apply.getApplyUserId())) {
            throw new BizException(PARAM_INVALID);
        }
        applyMapper.deleteApply(applyId);
    }

}
