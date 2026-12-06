package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemWidgetAwardEmojiUpdateInput(GitLabWorkItemAwardEmojiUpdateAction action, String name) {
    public GitLabWorkItemWidgetAwardEmojiUpdateInput {
        requireNonNull(action, "action");
        requireNonNull(name, "name");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("action", action, GitLabWorkItemAwardEmojiUpdateAction::value)
                .value("name", name)
                .build();
    }
}
