package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabUnionedEpicFilterInput(
        @Deprecated(since = "16.6") @Nullable List<String> labelName,
        @Nullable List<String> labelNames,
        @Deprecated(since = "16.6") @Nullable List<String> authorUsername,
        @Nullable List<String> authorUsernames,
        @Experimental @Nullable List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField) {
    public GitLabUnionedEpicFilterInput {
        labelName = ListUtils.copy(labelName);
        labelNames = ListUtils.copy(labelNames);
        authorUsername = ListUtils.copy(authorUsername);
        authorUsernames = ListUtils.copy(authorUsernames);
        customField = ListUtils.copy(customField);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("labelName", labelName)
                .value("labelNames", labelNames)
                .value("authorUsername", authorUsername)
                .value("authorUsernames", authorUsernames)
                .values("customField", customField, GitLabWorkItemWidgetCustomFieldFilterInputType::toVariable)
                .build();
    }
}
