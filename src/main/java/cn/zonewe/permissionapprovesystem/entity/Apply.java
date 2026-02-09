package cn.zonewe.permissionapprovesystem.entity;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class Apply {
    Long id;

    Long applyUserId;

    String name;

    String type;

    String reason;

    String status;

    LocalDateTime startTime;

    LocalDateTime endTime;

    List<String> moduleCodes;

    List<String> operationCodes;

    LocalDateTime applyTime;

    String license;
}