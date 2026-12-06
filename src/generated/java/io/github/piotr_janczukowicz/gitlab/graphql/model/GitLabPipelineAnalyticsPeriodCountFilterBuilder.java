package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabPipelineAnalyticsPeriodCountFilterBuilder {

    private GitLabPipelineAnalyticsJobStatus status;

    private GitLabPipelineAnalyticsPeriodCountFilterBuilder() {}

    public static GitLabPipelineAnalyticsPeriodCountFilterBuilder builder() {
        return new GitLabPipelineAnalyticsPeriodCountFilterBuilder();
    }

    public static GitLabPipelineAnalyticsPeriodCountFilterBuilder builder(final GitLabPipelineAnalyticsPeriodCountFilter from) {
        return new GitLabPipelineAnalyticsPeriodCountFilterBuilder()
                .status(from.status());
    }

    public GitLabPipelineAnalyticsPeriodCountFilterBuilder status(final GitLabPipelineAnalyticsJobStatus status) {
        this.status = status;
        return this;
    }

    public GitLabPipelineAnalyticsPeriodCountFilter build() {
        return new GitLabPipelineAnalyticsPeriodCountFilter(status);
    }
}
