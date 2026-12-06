package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemWidgetDescriptionInput(
        @Nullable String description, @Nullable GitLabTaskListToggleInput taskListToggle) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("description", description)
                .value("taskListToggle", taskListToggle, GitLabTaskListToggleInput::toVariable)
                .build();
    }
}
