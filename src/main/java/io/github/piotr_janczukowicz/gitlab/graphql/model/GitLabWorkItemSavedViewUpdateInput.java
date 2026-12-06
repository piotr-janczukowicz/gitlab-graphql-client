package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemSavedViewUpdateInput(
        @Nullable String clientMutationId,
        String id,
        @Nullable String name,
        @Nullable String description,
        @Nullable GitLabWorkItemSavedViewFilterInput filters,
        @Nullable GitLabJson displaySettings,
        @Nullable GitLabWorkItemSort sort,
        @Deprecated(since = "18.10") @Nullable Boolean privateValue,
        @Nullable Boolean isPrivate) {
    public GitLabWorkItemSavedViewUpdateInput {
        requireNonNull(id, "id");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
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
