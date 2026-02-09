package cn.zonewe.permissionapprovesystem.controller;
import cn.zonewe.permissionapprovesystem.config.DictProperties;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Data;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@Tag(name = "字典接口")
@RestController
@RequestMapping("/api/dict")
@Data
public class DictController {
    private final DictProperties dictProperties;

    public DictController(DictProperties dictProperties) {
        this.dictProperties = dictProperties;
    }

    @GetMapping
    @Operation(summary = "获得所有字典")
    public Map<String, Object> all() {
        Map<String, Object> res = new HashMap<>();
        res.put("applyTypes", dictProperties.getApplyTypes());
        res.put("applyStatus", dictProperties.getApplyStatus());
        res.put("modules", dictProperties.getModules());
        res.put("applyOperations", dictProperties.getApplyOperations());
        res.put("perms", dictProperties.getPerms());
        res.put("userOperations", dictProperties.getUserOperations());
        return res;
    }
}
