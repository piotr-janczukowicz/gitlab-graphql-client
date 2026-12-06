package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCiJobAnalyticsStatisticsCountFilterBuilder {

    private GitLabPipelineAnalyticsJobStatus status;

    private GitLabCiJobAnalyticsStatisticsCountFilterBuilder() {}

    public static GitLabCiJobAnalyticsStatisticsCountFilterBuilder builder() {
        return new GitLabCiJobAnalyticsStatisticsCountFilterBuilder();
    }

    public static GitLabCiJobAnalyticsStatisticsCountFilterBuilder builder(final GitLabCiJobAnalyticsStatisticsCountFilter from) {
        return new GitLabCiJobAnalyticsStatisticsCountFilterBuilder()
                .status(from.status());
    }

    public GitLabCiJobAnalyticsStatisticsCountFilterBuilder status(final GitLabPipelineAnalyticsJobStatus status) {
        this.status = status;
        return this;
    }

    public GitLabCiJobAnalyticsStatisticsCountFilter build() {
        return new GitLabCiJobAnalyticsStatisticsCountFilter(status);
    }
}
