package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabUpdateContainerProtectionRepositoryRuleInput(
        @Nullable String clientMutationId,
        String id,
        @Nullable String repositoryPathPattern,

        @Experimental @Nullable OptionalNull<GitLabContainerProtectionRepositoryRuleAccessLevel> minimumAccessLevelForDelete,

        @Nullable OptionalNull<GitLabContainerProtectionRepositoryRuleAccessLevel> minimumAccessLevelForPush) {
    public GitLabUpdateContainerProtectionRepositoryRuleInput {
        requireNonNull(id, "id");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("repositoryPathPattern", repositoryPathPattern)
                .clearable(
                        "minimumAccessLevelForDelete",
                        minimumAccessLevelForDelete,
                        GitLabContainerProtectionRepositoryRuleAccessLevel::value)
                .clearable(
                        "minimumAccessLevelForPush",
                        minimumAccessLevelForPush,
                        GitLabContainerProtectionRepositoryRuleAccessLevel::value)
                .build();
    }
}
