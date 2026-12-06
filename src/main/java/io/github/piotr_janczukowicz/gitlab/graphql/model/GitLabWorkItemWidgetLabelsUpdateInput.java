package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemWidgetLabelsUpdateInput(
        @Nullable List<String> addLabelIds, @Nullable List<String> removeLabelIds) {
    public GitLabWorkItemWidgetLabelsUpdateInput {
        addLabelIds = ListUtils.copy(addLabelIds);
        removeLabelIds = ListUtils.copy(removeLabelIds);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("addLabelIds", addLabelIds)
                .value("removeLabelIds", removeLabelIds)
                .build();
    }
}
