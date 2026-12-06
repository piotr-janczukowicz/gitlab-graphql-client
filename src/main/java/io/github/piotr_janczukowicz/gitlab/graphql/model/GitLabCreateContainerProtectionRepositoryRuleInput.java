package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabCreateContainerProtectionRepositoryRuleInput(
        @Nullable String clientMutationId,
        String projectPath,
        String repositoryPathPattern,
        @Experimental @Nullable GitLabContainerProtectionRepositoryRuleAccessLevel minimumAccessLevelForDelete,
        @Nullable GitLabContainerProtectionRepositoryRuleAccessLevel minimumAccessLevelForPush) {
    public GitLabCreateContainerProtectionRepositoryRuleInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(repositoryPathPattern, "repositoryPathPattern");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("repositoryPathPattern", repositoryPathPattern)
                .value(
                        "minimumAccessLevelForDelete",
                        minimumAccessLevelForDelete,
                        GitLabContainerProtectionRepositoryRuleAccessLevel::value)
                .value(
                        "minimumAccessLevelForPush",
                        minimumAccessLevelForPush,
                        GitLabContainerProtectionRepositoryRuleAccessLevel::value)
                .build();
    }
}
