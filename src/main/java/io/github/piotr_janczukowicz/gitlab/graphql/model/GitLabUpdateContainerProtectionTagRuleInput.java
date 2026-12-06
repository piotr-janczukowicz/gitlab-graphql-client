package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabUpdateContainerProtectionTagRuleInput(
        @Nullable String clientMutationId,
        String id,
        @Nullable String tagNamePattern,
        @Nullable OptionalNull<GitLabContainerProtectionTagRuleAccessLevel> minimumAccessLevelForDelete,
        @Nullable OptionalNull<GitLabContainerProtectionTagRuleAccessLevel> minimumAccessLevelForPush) {
    public GitLabUpdateContainerProtectionTagRuleInput {
        requireNonNull(id, "id");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("tagNamePattern", tagNamePattern)
                .clearable(
                        "minimumAccessLevelForDelete",
                        minimumAccessLevelForDelete,
                        GitLabContainerProtectionTagRuleAccessLevel::value)
                .clearable(
                        "minimumAccessLevelForPush",
                        minimumAccessLevelForPush,
                        GitLabContainerProtectionTagRuleAccessLevel::value)
                .build();
    }
}
