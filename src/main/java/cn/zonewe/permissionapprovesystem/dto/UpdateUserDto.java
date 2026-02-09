package cn.zonewe.permissionapprovesystem.dto;

import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.List;

@Data
public class UpdateUserDto {
    @Size(min = 2, max = 10, message = "用户名长度必须在 2 ~ 10")
    private String name;
    @Size(min = 1, max = 30, message = "昵称长度必须在  1 ~ 30")
    private String userName;

    private List<String> permCodes;
}

