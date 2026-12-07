package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabTimelogCategoryCreateInput(
        @Nullable String clientMutationId,
        String namespaceId,
        String name,
        @Nullable String description) {
    public GitLabTimelogCategoryCreateInput {
        requireNonNull(namespaceId, "namespaceId");
        requireNonNull(name, "name");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("namespaceId", namespaceId)
                .value("name", name)
                .value("description", description)
                .build();
    }
}
