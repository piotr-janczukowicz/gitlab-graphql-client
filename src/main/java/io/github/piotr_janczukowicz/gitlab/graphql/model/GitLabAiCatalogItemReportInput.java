package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAiCatalogItemReportInput(
        @Nullable String clientMutationId,
        String id,
        GitLabAiCatalogItemReportReason reason,
        @Nullable String body) {
    public GitLabAiCatalogItemReportInput {
        requireNonNull(id, "id");
        requireNonNull(reason, "reason");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("reason", reason, GitLabAiCatalogItemReportReason::value)
                .value("body", body)
                .build();
    }
}
