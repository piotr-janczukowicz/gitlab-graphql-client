package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabBulkEnableDevopsAdoptionNamespacesInput(
        @Nullable String clientMutationId,
        List<String> namespaceIds,
        @Nullable String displayNamespaceId) {
    public GitLabBulkEnableDevopsAdoptionNamespacesInput {
        namespaceIds = ListUtils.copyOf(namespaceIds, "namespaceIds");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("namespaceIds", namespaceIds)
                .value("displayNamespaceId", displayNamespaceId)
                .build();
    }
}
