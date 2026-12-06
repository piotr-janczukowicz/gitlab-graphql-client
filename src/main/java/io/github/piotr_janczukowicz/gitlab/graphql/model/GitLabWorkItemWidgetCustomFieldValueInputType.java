package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemWidgetCustomFieldValueInputType(
        String customFieldId,
        @Nullable List<String> selectedOptionIds,
        @Nullable Double numberValue,
        @Nullable String textValue,
        @Nullable LocalDate dateValue) {
    public GitLabWorkItemWidgetCustomFieldValueInputType {
        requireNonNull(customFieldId, "customFieldId");
        selectedOptionIds = ListUtils.copy(selectedOptionIds);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("customFieldId", customFieldId)
                .value("selectedOptionIds", selectedOptionIds)
                .value("numberValue", numberValue)
                .value("textValue", textValue)
                .value("dateValue", dateValue, Object::toString)
                .build();
    }
}
