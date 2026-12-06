package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemUserPreferenceUpdateInput(
        @Nullable String clientMutationId,
        String namespacePath,
        @Nullable String workItemTypeId,
        @Nullable GitLabWorkItemSort sort,
        @Nullable GitLabJson displaySettings) {
    public GitLabWorkItemUserPreferenceUpdateInput {
        requireNonNull(namespacePath, "namespacePath");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("namespacePath", namespacePath)
                .value("workItemTypeId", workItemTypeId)
                .value("sort", sort, GitLabWorkItemSort::value)
                .value("displaySettings", displaySettings)
                .build();
    }
}
