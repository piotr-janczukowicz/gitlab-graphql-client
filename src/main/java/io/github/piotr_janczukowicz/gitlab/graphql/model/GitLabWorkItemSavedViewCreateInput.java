package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemSavedViewCreateInput(
        @Nullable String clientMutationId,
        String namespacePath,
        String name,
        @Nullable String description,
        GitLabWorkItemSavedViewFilterInput filters,
        GitLabJson displaySettings,
        GitLabWorkItemSort sort,
        @Deprecated(since = "18.10") @Nullable Boolean privateValue,
        @Nullable Boolean isPrivate) {
    public GitLabWorkItemSavedViewCreateInput {
        requireNonNull(namespacePath, "namespacePath");
        requireNonNull(name, "name");
        requireNonNull(filters, "filters");
        requireNonNull(displaySettings, "displaySettings");
        requireNonNull(sort, "sort");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("namespacePath", namespacePath)
                .value("name", name)
                .value("description", description)
                .value("filters", filters, GitLabWorkItemSavedViewFilterInput::toVariable)
                .value("displaySettings", displaySettings)
                .value("sort", sort, GitLabWorkItemSort::value)
                .value("private", privateValue)
                .value("isPrivate", isPrivate)
                .build();
    }
}
