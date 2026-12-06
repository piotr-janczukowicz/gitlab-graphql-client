package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemResolveDiscussionsInput(
        @Nullable String discussionId, String noteableId) {
    public GitLabWorkItemResolveDiscussionsInput {
        requireNonNull(noteableId, "noteableId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("discussionId", discussionId)
                .value("noteableId", noteableId)
                .build();
    }
}
