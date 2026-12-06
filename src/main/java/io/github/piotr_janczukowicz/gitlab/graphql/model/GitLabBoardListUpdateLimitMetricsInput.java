package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabBoardListUpdateLimitMetricsInput(
        @Nullable String clientMutationId,
        String listId,
        @Nullable GitLabListLimitMetric limitMetric,
        @Nullable Integer maxIssueCount,
        @Nullable Integer maxIssueWeight) {
    public GitLabBoardListUpdateLimitMetricsInput {
        requireNonNull(listId, "listId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("listId", listId)
                .value("limitMetric", limitMetric, GitLabListLimitMetric::value)
                .value("maxIssueCount", maxIssueCount)
                .value("maxIssueWeight", maxIssueWeight)
                .build();
    }
}
