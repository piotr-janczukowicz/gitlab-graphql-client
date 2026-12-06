package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabEpicFilters(
        @Nullable List<String> labelName,
        @Nullable String authorUsername,
        @Nullable String myReactionEmoji,
        @Nullable GitLabNegatedEpicBoardIssueInput not,
        @Nullable GitLabUnionedEpicFilterInput or,
        @Nullable String search,
        @Nullable Boolean confidential,
        @Experimental @Nullable List<GitLabWorkItemWidgetCustomFieldFilterInputType> customField) {
    public GitLabEpicFilters {
        labelName = ListUtils.copy(labelName);
        customField = ListUtils.copy(customField);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("labelName", labelName)
                .value("authorUsername", authorUsername)
                .value("myReactionEmoji", myReactionEmoji)
                .value("not", not, GitLabNegatedEpicBoardIssueInput::toVariable)
                .value("or", or, GitLabUnionedEpicFilterInput::toVariable)
                .value("search", search)
                .value("confidential", confidential)
                .values("customField", customField, GitLabWorkItemWidgetCustomFieldFilterInputType::toVariable)
                .build();
    }
}
