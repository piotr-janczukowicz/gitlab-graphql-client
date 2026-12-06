package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabApprovalProjectRuleUpdateInput(
        @Nullable String clientMutationId,
        String id,
        String name,
        Integer approvalsRequired,
        @Nullable List<String> userIds,
        @Nullable List<String> groupIds,
        @Nullable Double coverageMinimumThreshold) {
    public GitLabApprovalProjectRuleUpdateInput {
        requireNonNull(id, "id");
        requireNonNull(name, "name");
        requireNonNull(approvalsRequired, "approvalsRequired");
        userIds = ListUtils.copy(userIds);
        groupIds = ListUtils.copy(groupIds);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("name", name)
                .value("approvalsRequired", approvalsRequired)
                .value("userIds", userIds)
                .value("groupIds", groupIds)
                .value("coverageMinimumThreshold", coverageMinimumThreshold)
                .build();
    }
}
