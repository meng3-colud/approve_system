package cn.zonewe.permissionapprovesystem.service;

import cn.zonewe.permissionapprovesystem.config.DictProperties;
import cn.zonewe.permissionapprovesystem.exception.BizException;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

import static cn.zonewe.permissionapprovesystem.common.CommonErrorCode.PARAM_INVALID;

@Service
public class DictService {
    private final Set<String> applyTypeCodes;
    private final Set<String> applyStatusCodes;
    private final Set<String> moduleCodes;
    private final Set<String> applyOperationCodes;
    private final Set<String> perms;
    private final Set<String> userOperations;

    public DictService(DictProperties dict) {
        this.applyTypeCodes = toCodeSet(dict.getApplyTypes());
        this.applyStatusCodes = toCodeSet(dict.getApplyStatus());
        this.moduleCodes = toCodeSet(dict.getModules());
        this.applyOperationCodes = toCodeSet(dict.getApplyOperations());
        this.perms = toCodeSet(dict.getPerms());
        this.userOperations = toCodeSet(dict.getUserOperations());
    }

    public void assertApplyType(String code) {
        assertOne(code, applyTypeCodes, "applyTypes");
    }

    public void assertApplyStatus(String code) {
        assertOne(code, applyStatusCodes, "applyStatus");
    }

    public void assertModules(Collection<String> codes) {
        assertAll(codes, moduleCodes, "modules");
    }

    public void assertApplyOperations(Collection<String> codes) {
        assertAll(codes, applyOperationCodes, "applyOperations");
    }

    public void assertPerms(Collection<String> codes) {
        assertAll(codes, perms, "perms");
    }

    public void assertUserOperations(Collection<String> codes) {
        assertAll(codes, userOperations, "userOperations");
    }

    public boolean isValidApplyType(String code) {
        return isIn(code, applyTypeCodes);
    }

    private Set<String> toCodeSet(List<DictProperties.Item> items) {
        if (items == null || items.isEmpty()) return Collections.emptySet();
        return items.stream()
                .map(DictProperties.Item::getCode)
                .filter(Objects::nonNull)
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .collect(Collectors.collectingAndThen(Collectors.toSet(), Collections::unmodifiableSet));
    }

    private boolean isIn(String code, Set<String> dictSet) {
        return code != null && dictSet.contains(code);
    }

    private void assertOne(String code, Set<String> dictSet, String dictName) {
        if (!isIn(code, dictSet)) {
            throw new BizException(PARAM_INVALID);
        }
    }

    private void assertAll(Collection<String> codes, Set<String> dictSet, String dictName) {
        if (codes == null || codes.isEmpty()) {
            throw new BizException(PARAM_INVALID);
        }
        for (String c : codes) {
            if (!isIn(c, dictSet)) {
                throw new BizException(PARAM_INVALID);
            }
        }
    }
}
