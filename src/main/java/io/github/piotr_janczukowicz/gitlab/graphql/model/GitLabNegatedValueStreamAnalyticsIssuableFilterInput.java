package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabNegatedValueStreamAnalyticsIssuableFilterInput(
        @Nullable List<String> assigneeUsernames,
        @Nullable String authorUsername,
        @Nullable String milestoneTitle,
        @Nullable List<String> labelNames,
        @Nullable String epicId,
        @Nullable String iterationId,
        @Nullable Integer weight,
        @Nullable String myReactionEmoji) {
    public GitLabNegatedValueStreamAnalyticsIssuableFilterInput {
        assigneeUsernames = ListUtils.copy(assigneeUsernames);
        labelNames = ListUtils.copy(labelNames);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("assigneeUsernames", assigneeUsernames)
                .value("authorUsername", authorUsername)
                .value("milestoneTitle", milestoneTitle)
                .value("labelNames", labelNames)
                .value("epicId", epicId)
                .value("iterationId", iterationId)
                .value("weight", weight)
                .value("myReactionEmoji", myReactionEmoji)
                .build();
    }
}
