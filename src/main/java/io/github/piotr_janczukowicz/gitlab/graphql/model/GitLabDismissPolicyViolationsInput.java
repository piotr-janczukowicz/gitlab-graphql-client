package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabDismissPolicyViolationsInput(
        @Nullable String clientMutationId,
        String projectPath,
        String iid,
        List<String> securityPolicyIds,
        List<GitLabDismissalType> dismissalTypes,
        String comment) {
    public GitLabDismissPolicyViolationsInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(iid, "iid");
        securityPolicyIds = ListUtils.copyOf(securityPolicyIds, "securityPolicyIds");
        dismissalTypes = ListUtils.copyOf(dismissalTypes, "dismissalTypes");
        requireNonNull(comment, "comment");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("iid", iid)
                .value("securityPolicyIds", securityPolicyIds)
                .values("dismissalTypes", dismissalTypes, GitLabDismissalType::value)
                .value("comment", comment)
                .build();
    }
}
