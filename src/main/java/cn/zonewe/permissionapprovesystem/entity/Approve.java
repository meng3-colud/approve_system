package cn.zonewe.permissionapprovesystem.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Approve {
    private Long id;

    private Long applyId;

    private String result;

    private String reason;

    private LocalDateTime approveTime;

    private Long approveUserId;

}
