package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabMergeRequestBypassSecurityPolicyInput(
        @Nullable String clientMutationId,
        String projectPath,
        String iid,
        List<String> securityPolicyIds,
        String reason) {
    public GitLabMergeRequestBypassSecurityPolicyInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(iid, "iid");
        securityPolicyIds = ListUtils.copyOf(securityPolicyIds, "securityPolicyIds");
        requireNonNull(reason, "reason");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("iid", iid)
                .value("securityPolicyIds", securityPolicyIds)
                .value("reason", reason)
                .build();
    }
}
