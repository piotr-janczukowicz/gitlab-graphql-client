package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabBranchProtectionInput(
        @Nullable List<GitLabMergeAccessLevelInput> mergeAccessLevels,
        @Nullable List<GitLabPushAccessLevelInput> pushAccessLevels,
        @Nullable Boolean allowForcePush,
        @Nullable Boolean codeOwnerApprovalRequired) {
    public GitLabBranchProtectionInput {
        mergeAccessLevels = ListUtils.copy(mergeAccessLevels);
        pushAccessLevels = ListUtils.copy(pushAccessLevels);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .values("mergeAccessLevels", mergeAccessLevels, GitLabMergeAccessLevelInput::toVariable)
                .values("pushAccessLevels", pushAccessLevels, GitLabPushAccessLevelInput::toVariable)
                .value("allowForcePush", allowForcePush)
                .value("codeOwnerApprovalRequired", codeOwnerApprovalRequired)
                .build();
    }
}
