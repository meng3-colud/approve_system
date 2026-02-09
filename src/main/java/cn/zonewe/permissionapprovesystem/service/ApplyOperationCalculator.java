package cn.zonewe.permissionapprovesystem.service;

import cn.zonewe.permissionapprovesystem.common.ApplyOperation;
import cn.zonewe.permissionapprovesystem.entity.Apply;
import cn.zonewe.permissionapprovesystem.utils.CurrentUser;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ApplyOperationCalculator {
    public List<String> calc(Apply apply) {
    List<String> ops = new ArrayList<>();

    Long currentUserId = CurrentUser.requireId();

    // 1️⃣ 所有人都能看
    ops.add(ApplyOperation.VIEW.name());

    // 2️⃣ 审批
    if (CurrentUser.has("APPROVE_HANDLE")) {
        ops.add(ApplyOperation.APPROVE.name());
    }

    // 3️⃣ 修改 / 删除
    boolean isOwner = currentUserId != null
            && currentUserId.equals(apply.getApplyUserId());

    boolean canEdit = CurrentUser.has("APPLY_CREATE")
            && isOwner
            && "pending".equals(apply.getStatus());

    if (canEdit) {
        ops.add(ApplyOperation.UPDATE.name());
        ops.add(ApplyOperation.DELETE.name());
    }

    // 4️⃣ 下载
    if ("approved".equals(apply.getStatus())) {
        ops.add(ApplyOperation.DOWNLOAD.name());
    }

    return ops;
 }
}
