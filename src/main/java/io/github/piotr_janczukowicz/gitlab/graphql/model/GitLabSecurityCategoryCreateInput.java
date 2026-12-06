package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabSecurityCategoryCreateInput(
        @Nullable String clientMutationId,
        @Nullable String description,
        @Nullable Boolean multipleSelection,
        String name,
        String namespaceId) {
    public GitLabSecurityCategoryCreateInput {
        requireNonNull(name, "name");
        requireNonNull(namespaceId, "namespaceId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("description", description)
                .value("multipleSelection", multipleSelection)
                .value("name", name)
                .value("namespaceId", namespaceId)
                .build();
    }
}
