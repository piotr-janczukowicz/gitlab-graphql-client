package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemAddClosingMergeRequestInput(
        @Nullable String clientMutationId,
        @Nullable String contextNamespacePath,
        String id,
        String mergeRequestReference) {
    public GitLabWorkItemAddClosingMergeRequestInput {
        requireNonNull(id, "id");
        requireNonNull(mergeRequestReference, "mergeRequestReference");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("contextNamespacePath", contextNamespacePath)
                .value("id", id)
                .value("mergeRequestReference", mergeRequestReference)
                .build();
    }
}
