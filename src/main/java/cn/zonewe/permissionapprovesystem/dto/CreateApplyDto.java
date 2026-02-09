package cn.zonewe.permissionapprovesystem.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class CreateApplyDto {
    @NotBlank(message = "项目名称不能为空")
    @Size(max = 100, message = "项目名称不能超过100字")
    String name;

    @NotBlank(message = "申请原因不能为空")
    @Size(max = 500, message = "申请原因不能超过500字")
    String reason;

    @NotBlank(message = "时间不能为空")
    LocalDateTime startTime;

    @NotBlank(message = "时间不能为空")
    LocalDateTime endTime;

    @NotBlank(message = "申请类型不能为空")
    String type;

    @NotBlank(message = "申请模块不能为空")
    List<String> moduleCodes;

}
