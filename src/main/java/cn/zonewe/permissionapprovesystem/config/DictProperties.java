package cn.zonewe.permissionapprovesystem.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.List;

@Data
@Component
@ConfigurationProperties(prefix = "app.dict")
public class DictProperties {
    private List<Item> applyTypes;
    private List<Item> applyStatus;
    private List<Item> modules;
    private List<Item> operations;
    private List<Item> perms;

    @Data
    public static class Item {
        private String code;
        private String name;
    }
}
