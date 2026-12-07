package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWikiPageCreateInput(
        @Nullable String clientMutationId,
        @Nullable String projectId,
        String title,
        String content,
        @Nullable GitLabWikiPageFormat format,
        @Nullable String namespaceId) {
    public GitLabWikiPageCreateInput {
        requireNonNull(title, "title");
        requireNonNull(content, "content");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectId", projectId)
                .value("title", title)
                .value("content", content)
                .value("format", format, GitLabWikiPageFormat::value)
                .value("namespaceId", namespaceId)
                .build();
    }
}
