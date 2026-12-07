package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWikiPageUpdateInput(
        @Nullable String clientMutationId,
        @Nullable String projectId,
        String slug,
        @Nullable String title,
        @Nullable String content,
        @Nullable GitLabWikiPageFormat format,
        @Nullable String namespaceId) {
    public GitLabWikiPageUpdateInput {
        requireNonNull(slug, "slug");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectId", projectId)
                .value("slug", slug)
                .value("title", title)
                .value("content", content)
                .value("format", format, GitLabWikiPageFormat::value)
                .value("namespaceId", namespaceId)
                .build();
    }
}
