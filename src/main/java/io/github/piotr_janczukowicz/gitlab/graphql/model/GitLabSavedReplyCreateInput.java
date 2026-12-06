package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabSavedReplyCreateInput(@Nullable String clientMutationId, String name, String content) {
    public GitLabSavedReplyCreateInput {
        requireNonNull(name, "name");
        requireNonNull(content, "content");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("name", name)
                .value("content", content)
                .build();
    }
}
