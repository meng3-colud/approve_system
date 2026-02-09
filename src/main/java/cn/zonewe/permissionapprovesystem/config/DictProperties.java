package cn.zonewe.permissionapprovesystem.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Data
@Component
@ConfigurationProperties(prefix = "app.dict")
public class DictProperties {
    private List<Item> applyTypes = new ArrayList<>();
    private List<Item> applyStatus = new ArrayList<>();
    private List<Item> modules = new ArrayList<>();
    private List<Item> applyOperations = new ArrayList<>();
    private List<Item> perms = new ArrayList<>();
    private List<Item> userOperations = new ArrayList<>();

    @Data
    public static class Item {
        private String code;
        private String name;
    }
}
