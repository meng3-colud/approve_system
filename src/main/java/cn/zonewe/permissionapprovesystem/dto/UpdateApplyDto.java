package cn.zonewe.permissionapprovesystem.dto;

import lombok.Data;

import java.util.List;

@Data
public class UpdateApplyDto {
    private String name;

    private String reason;

    private String type;

    private String startTime;

    private String endTime;

    private List<String> moduleCodes;
}
