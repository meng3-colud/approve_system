package cn.zonewe.permissionapprovesystem.controller;

import cn.zonewe.permissionapprovesystem.dto.ApproveDto;
import cn.zonewe.permissionapprovesystem.dto.CreateApplyDto;
import cn.zonewe.permissionapprovesystem.dto.PageQueryDto;
import cn.zonewe.permissionapprovesystem.dto.UpdateApplyDto;
import cn.zonewe.permissionapprovesystem.entity.Apply;
import cn.zonewe.permissionapprovesystem.mapper.ApplyMapper;
import cn.zonewe.permissionapprovesystem.service.ApplyService;
import cn.zonewe.permissionapprovesystem.service.RequirePerm;
import cn.zonewe.permissionapprovesystem.vo.PageResult;
import cn.zonewe.permissionapprovesystem.vo.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Tag(name = "申请有关接口")
@RestController
@RequestMapping("/api/apply")
public class ApplyController {

    private final ApplyService applyService;
    private final ApplyMapper applyMapper;

    ApplyController(ApplyService applyService,ApplyMapper applyMapper) {
        this.applyService = applyService;
        this.applyMapper = applyMapper;
    }

    @Operation(summary = "新增申请")
    @PostMapping
    @RequirePerm("APPLY_CREATE")
    public Result<Apply> createApply(@RequestBody CreateApplyDto createApplyDto) {
        return Result.success(applyService.createApply(createApplyDto));
    }

    @Operation(summary = "更新申请")
    @PostMapping("/{applyId}")
    @RequirePerm("APPLY_CREATE")
    public Result<Apply> updateApply(@PathVariable Long applyId, @RequestBody UpdateApplyDto updateApplyDto) {
        Apply result = applyService.updateApply(applyId, updateApplyDto);
        return Result.success(result);
    }

    @Operation(summary = "分页")
    @GetMapping
    public Result<PageResult<Apply>> pageQuery(PageQueryDto applyPageQueryDto) {
        PageResult<Apply> pageResult = applyService.pageQuery(applyPageQueryDto);
        return Result.success(pageResult);
    }

    @Operation(summary = "查询已通过的申请")
    @GetMapping("/records")
    @RequirePerm("APPLY_VIEW")
    public Result<PageResult<Apply>> queryApplyRecords(PageQueryDto pageQueryDto) {
        PageResult<Apply> pageResult = applyService.pageQueryInRecords(pageQueryDto);
        return Result.success(pageResult);
    }

    @Operation(summary = "查询我发起的申请")
    @GetMapping("/mine")
    public Result<PageResult<Apply>> queryApplyMine(PageQueryDto pageQueryDto) {
        PageResult<Apply> pageResult = applyService.pageQueryInMine(pageQueryDto);
        return Result.success(pageResult);
    }

    @Operation(summary = "审批申请")
    @PostMapping("/{applyId}/approval")
    @RequirePerm("APPROVE_HANDLE")
    public Result approveApply(@PathVariable Long applyId ,@RequestBody ApproveDto approveDto){
        applyService.approve(applyId , approveDto);
        return Result.success(null);
    }

    @Operation(summary = "删除")
    @DeleteMapping("{applyId}")
    @RequirePerm("APPLY_CREATE")
    public Result deleteApply(@PathVariable Long applyId){
        applyService.deleteApply(applyId);
        return Result.success(null);
    }

    @Operation(summary = "下载 license ")
    @GetMapping(value = "/{id}/license", produces = "text/plain;charset=UTF-8")
    public ResponseEntity<byte[]> download(@PathVariable Long id, HttpSession session) {
        String text = applyMapper.findById(id).getLicense();

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=license-" + id + ".txt")
                .contentType(MediaType.TEXT_PLAIN)
                .body(text.getBytes(StandardCharsets.UTF_8));
    }

}
