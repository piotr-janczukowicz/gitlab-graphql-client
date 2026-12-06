package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemRelativeDateFiltersInput(
        @Nullable GitLabWorkItemRelativeDateInput createdAfter,
        @Nullable GitLabWorkItemRelativeDateInput createdBefore,
        @Nullable GitLabWorkItemRelativeDateInput updatedAfter,
        @Nullable GitLabWorkItemRelativeDateInput updatedBefore,
        @Nullable GitLabWorkItemRelativeDateInput closedAfter,
        @Nullable GitLabWorkItemRelativeDateInput closedBefore,
        @Nullable GitLabWorkItemRelativeDateInput dueAfter,
        @Nullable GitLabWorkItemRelativeDateInput dueBefore) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("createdAfter", createdAfter, GitLabWorkItemRelativeDateInput::toVariable)
                .value("createdBefore", createdBefore, GitLabWorkItemRelativeDateInput::toVariable)
                .value("updatedAfter", updatedAfter, GitLabWorkItemRelativeDateInput::toVariable)
                .value("updatedBefore", updatedBefore, GitLabWorkItemRelativeDateInput::toVariable)
                .value("closedAfter", closedAfter, GitLabWorkItemRelativeDateInput::toVariable)
                .value("closedBefore", closedBefore, GitLabWorkItemRelativeDateInput::toVariable)
                .value("dueAfter", dueAfter, GitLabWorkItemRelativeDateInput::toVariable)
                .value("dueBefore", dueBefore, GitLabWorkItemRelativeDateInput::toVariable)
                .build();
    }
}
