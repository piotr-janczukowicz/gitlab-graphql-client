package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabCiJobTokenScopeAddGroupOrProjectInput(
        @Nullable String clientMutationId,
        String projectPath,
        String targetPath,
        @Experimental @Nullable Boolean defaultPermissions,
        @Experimental @Nullable List<GitLabCiJobTokenScopePolicies> jobTokenPolicies) {
    public GitLabCiJobTokenScopeAddGroupOrProjectInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(targetPath, "targetPath");
        jobTokenPolicies = ListUtils.copy(jobTokenPolicies);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("targetPath", targetPath)
                .value("defaultPermissions", defaultPermissions)
                .values("jobTokenPolicies", jobTokenPolicies, GitLabCiJobTokenScopePolicies::value)
                .build();
    }
}
