package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.time.LocalDate;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemWidgetStartAndDueDateUpdateInput(
        @Nullable LocalDate dueDate,
        @Nullable LocalDate startDate,
        @Nullable Boolean isFixed) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("dueDate", dueDate, Object::toString)
                .value("startDate", startDate, Object::toString)
                .value("isFixed", isFixed)
                .build();
    }
}
