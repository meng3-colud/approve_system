package cn.zonewe.permissionapprovesystem.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ApproveDto {
    @NotBlank
    private String result; // approved / rejected

    private String reason; // rejected 必填
}
