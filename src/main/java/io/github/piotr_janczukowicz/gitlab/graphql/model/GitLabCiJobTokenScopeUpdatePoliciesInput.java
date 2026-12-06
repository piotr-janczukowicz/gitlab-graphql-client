package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabCiJobTokenScopeUpdatePoliciesInput(
        @Nullable String clientMutationId,
        String projectPath,
        String targetPath,
        Boolean defaultPermissions,
        List<GitLabCiJobTokenScopePolicies> jobTokenPolicies) {
    public GitLabCiJobTokenScopeUpdatePoliciesInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(targetPath, "targetPath");
        requireNonNull(defaultPermissions, "defaultPermissions");
        jobTokenPolicies = ListUtils.copyOf(jobTokenPolicies, "jobTokenPolicies");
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
