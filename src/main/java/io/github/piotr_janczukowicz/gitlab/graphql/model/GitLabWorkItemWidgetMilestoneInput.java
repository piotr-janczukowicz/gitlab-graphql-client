package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemWidgetMilestoneInput(@Nullable String milestoneId) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder().value("milestoneId", milestoneId).build();
    }
}
