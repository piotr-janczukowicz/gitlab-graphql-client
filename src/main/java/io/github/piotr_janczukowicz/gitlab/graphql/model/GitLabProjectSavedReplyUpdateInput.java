package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabProjectSavedReplyUpdateInput(
        @Nullable String clientMutationId, String name, String content, String id) {
    public GitLabProjectSavedReplyUpdateInput {
        requireNonNull(name, "name");
        requireNonNull(content, "content");
        requireNonNull(id, "id");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("name", name)
                .value("content", content)
                .value("id", id)
                .build();
    }
}
