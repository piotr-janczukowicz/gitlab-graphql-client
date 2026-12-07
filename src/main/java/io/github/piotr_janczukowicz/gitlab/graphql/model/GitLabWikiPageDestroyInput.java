package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWikiPageDestroyInput(
        @Nullable String clientMutationId,
        @Nullable String projectId,
        String slug,
        @Nullable String namespaceId) {
    public GitLabWikiPageDestroyInput {
        requireNonNull(slug, "slug");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectId", projectId)
                .value("slug", slug)
                .value("namespaceId", namespaceId)
                .build();
    }
}
