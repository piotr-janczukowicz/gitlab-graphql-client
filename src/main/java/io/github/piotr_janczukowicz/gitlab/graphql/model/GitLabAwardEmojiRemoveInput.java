package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabAwardEmojiRemoveInput(@Nullable String clientMutationId, String awardableId, String name) {
    public GitLabAwardEmojiRemoveInput {
        requireNonNull(awardableId, "awardableId");
        requireNonNull(name, "name");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("awardableId", awardableId)
                .value("name", name)
                .build();
    }
}
