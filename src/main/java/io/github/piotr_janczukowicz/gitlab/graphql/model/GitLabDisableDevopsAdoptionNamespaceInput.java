package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabDisableDevopsAdoptionNamespaceInput(
        @Nullable String clientMutationId, List<String> id) {
    public GitLabDisableDevopsAdoptionNamespaceInput {
        id = ListUtils.copyOf(id, "id");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .build();
    }
}
