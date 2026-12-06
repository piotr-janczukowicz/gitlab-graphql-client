package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabCreateContainerProtectionTagRuleInput(
        @Nullable String clientMutationId,
        String projectPath,
        String tagNamePattern,
        @Nullable GitLabContainerProtectionTagRuleAccessLevel minimumAccessLevelForDelete,
        @Nullable GitLabContainerProtectionTagRuleAccessLevel minimumAccessLevelForPush) {
    public GitLabCreateContainerProtectionTagRuleInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(tagNamePattern, "tagNamePattern");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("tagNamePattern", tagNamePattern)
                .value(
                        "minimumAccessLevelForDelete",
                        minimumAccessLevelForDelete,
                        GitLabContainerProtectionTagRuleAccessLevel::value)
                .value(
                        "minimumAccessLevelForPush",
                        minimumAccessLevelForPush,
                        GitLabContainerProtectionTagRuleAccessLevel::value)
                .build();
    }
}
