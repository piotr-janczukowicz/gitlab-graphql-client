package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabUpsertUserBudgetCapOverridesInput(
        @Nullable String clientMutationId,
        List<GitLabBudgetCapUserOverrideInput> overrides,
        @Nullable String namespacePath,
        @Experimental @Nullable String organizationId) {
    public GitLabUpsertUserBudgetCapOverridesInput {
        overrides = ListUtils.copyOf(overrides, "overrides");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .values("overrides", overrides, GitLabBudgetCapUserOverrideInput::toVariable)
                .value("namespacePath", namespacePath)
                .value("organizationId", organizationId)
                .build();
    }
}
