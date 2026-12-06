package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabBranchRuleApprovalProjectRuleCreateInput(
        @Nullable String clientMutationId,
        String branchRuleId,
        String name,
        Integer approvalsRequired,
        @Nullable List<String> userIds,
        @Nullable List<String> groupIds,
        @Nullable Double coverageMinimumThreshold) {
    public GitLabBranchRuleApprovalProjectRuleCreateInput {
        requireNonNull(branchRuleId, "branchRuleId");
        requireNonNull(name, "name");
        requireNonNull(approvalsRequired, "approvalsRequired");
        userIds = ListUtils.copy(userIds);
        groupIds = ListUtils.copy(groupIds);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("branchRuleId", branchRuleId)
                .value("name", name)
                .value("approvalsRequired", approvalsRequired)
                .value("userIds", userIds)
                .value("groupIds", groupIds)
                .value("coverageMinimumThreshold", coverageMinimumThreshold)
                .build();
    }
}
