package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemWidgetCustomFieldFilterInputType(
        @Nullable String customFieldId,
        @Nullable String customFieldName,
        @Nullable List<String> selectedOptionIds,
        @Nullable List<String> selectedOptionValues) {
    public GitLabWorkItemWidgetCustomFieldFilterInputType {
        selectedOptionIds = ListUtils.copy(selectedOptionIds);
        selectedOptionValues = ListUtils.copy(selectedOptionValues);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("customFieldId", customFieldId)
                .value("customFieldName", customFieldName)
                .value("selectedOptionIds", selectedOptionIds)
                .value("selectedOptionValues", selectedOptionValues)
                .build();
    }
}
