package cn.zonewe.permissionapprovesystem.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Data;

@Data
public class PageQueryDto {
    @Min(value = 1, message = "page 不能小于 1")
    private int page = 1;

    @Min(value = 1, message = "size 不能小于 1")
    @Max(value = 100, message = "size 不能大于 100")
    private int size = 10;

    private String keyword;
}
