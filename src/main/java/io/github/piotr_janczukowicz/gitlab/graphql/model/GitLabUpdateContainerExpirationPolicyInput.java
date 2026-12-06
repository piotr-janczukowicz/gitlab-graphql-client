package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabUpdateContainerExpirationPolicyInput(
        @Nullable String clientMutationId,
        String projectPath,
        @Nullable Boolean enabled,
        @Nullable GitLabContainerExpirationPolicyCadenceEnum cadence,
        @Nullable GitLabContainerExpirationPolicyOlderThanEnum olderThan,
        @Nullable GitLabContainerExpirationPolicyKeepEnum keepN,
        @Nullable String nameRegex,
        @Nullable String nameRegexKeep) {
    public GitLabUpdateContainerExpirationPolicyInput {
        requireNonNull(projectPath, "projectPath");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("enabled", enabled)
                .value("cadence", cadence, GitLabContainerExpirationPolicyCadenceEnum::value)
                .value("olderThan", olderThan, GitLabContainerExpirationPolicyOlderThanEnum::value)
                .value("keepN", keepN, GitLabContainerExpirationPolicyKeepEnum::value)
                .value("nameRegex", nameRegex)
                .value("nameRegexKeep", nameRegexKeep)
                .build();
    }
}
