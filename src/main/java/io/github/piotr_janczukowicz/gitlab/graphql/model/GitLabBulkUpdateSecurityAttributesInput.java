package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabBulkUpdateSecurityAttributesInput(
        @Nullable String clientMutationId,
        List<String> items,
        List<String> attributes,
        GitLabSecurityAttributeBulkUpdateMode mode) {
    public GitLabBulkUpdateSecurityAttributesInput {
        items = ListUtils.copyOf(items, "items");
        attributes = ListUtils.copyOf(attributes, "attributes");
        requireNonNull(mode, "mode");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("items", items)
                .value("attributes", attributes)
                .value("mode", mode, GitLabSecurityAttributeBulkUpdateMode::value)
                .build();
    }
}
