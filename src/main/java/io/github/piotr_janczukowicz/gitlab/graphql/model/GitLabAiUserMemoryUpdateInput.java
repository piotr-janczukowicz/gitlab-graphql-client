package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAiUserMemoryUpdateInput(
        @Nullable String clientMutationId,
        @Nullable String namespaceId,
        @Nullable String organizationId,
        @Nullable OptionalNull<String> content,
        @Experimental @Nullable OptionalNull<String> version) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("namespaceId", namespaceId)
                .value("organizationId", organizationId)
                .clearable("content", content)
                .clearable("version", version)
                .build();
    }
}
