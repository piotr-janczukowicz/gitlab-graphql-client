package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabBoardListUpdateLimitMetricsInputBuilder {

    private String clientMutationId;
    private String listId;
    private GitLabListLimitMetric limitMetric;
    private Integer maxIssueCount;
    private Integer maxIssueWeight;

    private GitLabBoardListUpdateLimitMetricsInputBuilder() {}

    public static GitLabBoardListUpdateLimitMetricsInputBuilder builder() {
        return new GitLabBoardListUpdateLimitMetricsInputBuilder();
    }

    public static GitLabBoardListUpdateLimitMetricsInputBuilder builder(final GitLabBoardListUpdateLimitMetricsInput from) {
        return new GitLabBoardListUpdateLimitMetricsInputBuilder()
                .clientMutationId(from.clientMutationId())
                .listId(from.listId())
                .limitMetric(from.limitMetric())
                .maxIssueCount(from.maxIssueCount())
                .maxIssueWeight(from.maxIssueWeight());
    }

    public GitLabBoardListUpdateLimitMetricsInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabBoardListUpdateLimitMetricsInputBuilder listId(final String listId) {
        this.listId = listId;
        return this;
    }

    public GitLabBoardListUpdateLimitMetricsInputBuilder limitMetric(final GitLabListLimitMetric limitMetric) {
        this.limitMetric = limitMetric;
        return this;
    }

    public GitLabBoardListUpdateLimitMetricsInputBuilder maxIssueCount(final Integer maxIssueCount) {
        this.maxIssueCount = maxIssueCount;
        return this;
    }

    public GitLabBoardListUpdateLimitMetricsInputBuilder maxIssueWeight(final Integer maxIssueWeight) {
        this.maxIssueWeight = maxIssueWeight;
        return this;
    }

    public GitLabBoardListUpdateLimitMetricsInput build() {
        return new GitLabBoardListUpdateLimitMetricsInput(clientMutationId, listId, limitMetric, maxIssueCount, maxIssueWeight);
    }
}
