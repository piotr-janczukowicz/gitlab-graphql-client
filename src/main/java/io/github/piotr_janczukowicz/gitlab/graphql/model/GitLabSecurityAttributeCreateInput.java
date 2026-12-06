package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabSecurityAttributeCreateInput(
        @Nullable String clientMutationId,
        List<GitLabSecurityAttributeInput> attributes,
        String categoryId,
        String namespaceId) {
    public GitLabSecurityAttributeCreateInput {
        attributes = ListUtils.copyOf(attributes, "attributes");
        requireNonNull(categoryId, "categoryId");
        requireNonNull(namespaceId, "namespaceId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .values("attributes", attributes, GitLabSecurityAttributeInput::toVariable)
                .value("categoryId", categoryId)
                .value("namespaceId", namespaceId)
                .build();
    }
}
