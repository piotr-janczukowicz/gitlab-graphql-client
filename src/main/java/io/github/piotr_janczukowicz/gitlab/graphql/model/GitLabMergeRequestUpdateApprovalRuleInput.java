package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabMergeRequestUpdateApprovalRuleInput(
        @Nullable String clientMutationId,
        String projectPath,
        String iid,
        Integer approvalsRequired,
        Integer approvalRuleId,
        String name,
        @Nullable List<String> groupIds,
        @Nullable List<String> userIds,
        @Nullable Boolean removeHiddenGroups) {
    public GitLabMergeRequestUpdateApprovalRuleInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(iid, "iid");
        requireNonNull(approvalsRequired, "approvalsRequired");
        requireNonNull(approvalRuleId, "approvalRuleId");
        requireNonNull(name, "name");
        groupIds = ListUtils.copy(groupIds);
        userIds = ListUtils.copy(userIds);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("iid", iid)
                .value("approvalsRequired", approvalsRequired)
                .value("approvalRuleId", approvalRuleId)
                .value("name", name)
                .value("groupIds", groupIds)
                .value("userIds", userIds)
                .value("removeHiddenGroups", removeHiddenGroups)
                .build();
    }
}
