package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabEchoCreateInput(
        @Nullable String clientMutationId,
        @Nullable List<String> errors,
        @Nullable List<String> messages) {
    public GitLabEchoCreateInput {
        errors = ListUtils.copy(errors);
        messages = ListUtils.copy(messages);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("errors", errors)
                .value("messages", messages)
                .build();
    }
}
