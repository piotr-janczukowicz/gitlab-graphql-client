package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemTypeUpdateInput(
        @Nullable String clientMutationId,
        String id,
        @Nullable String name,
        @Nullable String iconName,
        @Nullable Boolean archive,
        @Nullable String fullPath,
        @Nullable Boolean enabledByDefaultForNewNamespaces) {
    public GitLabWorkItemTypeUpdateInput {
        requireNonNull(id, "id");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("name", name)
                .value("iconName", iconName)
                .value("archive", archive)
                .value("fullPath", fullPath)
                .value("enabledByDefaultForNewNamespaces", enabledByDefaultForNewNamespaces)
                .build();
    }
}
