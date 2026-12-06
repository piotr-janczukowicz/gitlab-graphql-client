package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemWidgetCurrentUserTodosInput(
        GitLabWorkItemTodoUpdateAction action, @Nullable String todoId) {
    public GitLabWorkItemWidgetCurrentUserTodosInput {
        requireNonNull(action, "action");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("action", action, GitLabWorkItemTodoUpdateAction::value)
                .value("todoId", todoId)
                .build();
    }
}
