package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCiJobAnalyticsStatisticsRateFilterBuilder {

    private GitLabPipelineAnalyticsJobStatus status;

    private GitLabCiJobAnalyticsStatisticsRateFilterBuilder() {}

    public static GitLabCiJobAnalyticsStatisticsRateFilterBuilder builder() {
        return new GitLabCiJobAnalyticsStatisticsRateFilterBuilder();
    }

    public static GitLabCiJobAnalyticsStatisticsRateFilterBuilder builder(final GitLabCiJobAnalyticsStatisticsRateFilter from) {
        return new GitLabCiJobAnalyticsStatisticsRateFilterBuilder()
                .status(from.status());
    }

    public GitLabCiJobAnalyticsStatisticsRateFilterBuilder status(final GitLabPipelineAnalyticsJobStatus status) {
        this.status = status;
        return this;
    }

    public GitLabCiJobAnalyticsStatisticsRateFilter build() {
        return new GitLabCiJobAnalyticsStatisticsRateFilter(status);
    }
}
