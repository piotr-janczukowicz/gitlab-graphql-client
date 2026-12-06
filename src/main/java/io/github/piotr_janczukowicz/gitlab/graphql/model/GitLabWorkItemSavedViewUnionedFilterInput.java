package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemSavedViewUnionedFilterInput(
        @Nullable List<String> assigneeUsernames,
        @Nullable List<String> authorUsernames,
        @Nullable List<String> labelNames,
        @Nullable List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField) {
    public GitLabWorkItemSavedViewUnionedFilterInput {
        assigneeUsernames = ListUtils.copy(assigneeUsernames);
        authorUsernames = ListUtils.copy(authorUsernames);
        labelNames = ListUtils.copy(labelNames);
        customField = ListUtils.copy(customField);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("assigneeUsernames", assigneeUsernames)
                .value("authorUsernames", authorUsernames)
                .value("labelNames", labelNames)
                .values("customField", customField, GitLabWorkItemWidgetCustomFieldFilterInputType::toVariable)
                .build();
    }
}
