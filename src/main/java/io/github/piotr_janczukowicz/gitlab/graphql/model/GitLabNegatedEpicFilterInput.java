package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabNegatedEpicFilterInput(
        @Nullable List<String> labelName,
        @Nullable String authorUsername,
        @Nullable String myReactionEmoji,
        @Experimental @Nullable List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField) {
    public GitLabNegatedEpicFilterInput {
        labelName = ListUtils.copy(labelName);
        customField = ListUtils.copy(customField);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("labelName", labelName)
                .value("authorUsername", authorUsername)
                .value("myReactionEmoji", myReactionEmoji)
                .values("customField", customField, GitLabWorkItemWidgetCustomFieldFilterInputType::toVariable)
                .build();
    }
}
