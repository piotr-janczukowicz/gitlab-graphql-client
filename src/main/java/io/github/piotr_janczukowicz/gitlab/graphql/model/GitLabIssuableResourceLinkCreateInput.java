package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabIssuableResourceLinkCreateInput(
        @Nullable String clientMutationId,
        String id,
        String link,
        @Nullable String linkText,
        @Nullable GitLabIssuableResourceLinkType linkType) {
    public GitLabIssuableResourceLinkCreateInput {
        requireNonNull(id, "id");
        requireNonNull(link, "link");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("link", link)
                .value("linkText", linkText)
                .value("linkType", linkType, GitLabIssuableResourceLinkType::value)
                .build();
    }
}
