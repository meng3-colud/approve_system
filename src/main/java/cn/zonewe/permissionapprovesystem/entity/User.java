package cn.zonewe.permissionapprovesystem.entity;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class User {
    private Long id;

    private String name;

    private String userName;

    private String password;

    private List<String> permCodes;

    private List<String> operationCodes;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

    private Long createUserId;

    private Long updateUserId;
}
