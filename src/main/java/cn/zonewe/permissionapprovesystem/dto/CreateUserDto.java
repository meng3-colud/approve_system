package cn.zonewe.permissionapprovesystem.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.List;

@Data
public class CreateUserDto {
    @NotBlank(message = "用户名不能为空")
    @Size(min = 2, max = 10, message = "用户名长度必须在 2 ~ 10")
    private String name;

    @NotBlank(message = "昵称不能为空")
    @Size(min = 3, max = 30, message = "昵称长度必须在 3 ~ 30")
    private String userName;

    @NotBlank(message = "密码不能为空")
    @Size(min = 6, max = 18, message = "密码长度必须在 6~18")
    private String password;

    private List<String> permCodes;

}
