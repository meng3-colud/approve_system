package cn.zonewe.permissionapprovesystem.controller;

import cn.zonewe.permissionapprovesystem.config.DictProperties;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

@Tag(name = "字典相关接口")
@RestController
public class DictController {

    private final DictProperties dict;

    public DictController(DictProperties dict) {
        this.dict = dict;
    }

    @GetMapping("/api/dict")
    @Operation(summary = "获得所有字典")
    public Map<String, Object> all() {
        Map<String, Object> res = new LinkedHashMap<>();
        res.put("APPLY_TYPES", dict.getApplyTypes());
        res.put("APPLY_STATUS", dict.getApplyStatus());
        res.put("MODULES", dict.getModules());
        res.put("OPERATIONS", dict.getOperations());
        res.put("PERMS", dict.getPerms());
        return res;
    }
}