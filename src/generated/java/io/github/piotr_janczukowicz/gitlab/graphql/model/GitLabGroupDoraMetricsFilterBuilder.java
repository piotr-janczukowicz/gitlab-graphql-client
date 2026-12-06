package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabGroupDoraMetricsFilterBuilder {

    private LocalDate startDate;
    private LocalDate endDate;
    private GitLabDoraMetricBucketingInterval interval;
    private List<GitLabDeploymentTier> environmentTiers;

    private GitLabGroupDoraMetricsFilterBuilder() {}

    public static GitLabGroupDoraMetricsFilterBuilder builder() {
        return new GitLabGroupDoraMetricsFilterBuilder();
    }

    public static GitLabGroupDoraMetricsFilterBuilder builder(final GitLabGroupDoraMetricsFilter from) {
        return new GitLabGroupDoraMetricsFilterBuilder()
                .startDate(from.startDate())
                .endDate(from.endDate())
                .interval(from.interval())
                .environmentTiers(from.environmentTiers());
    }

    public GitLabGroupDoraMetricsFilterBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabGroupDoraMetricsFilterBuilder endDate(final LocalDate endDate) {
        this.endDate = endDate;
        return this;
    }

    public GitLabGroupDoraMetricsFilterBuilder interval(final GitLabDoraMetricBucketingInterval interval) {
        this.interval = interval;
        return this;
    }

    public GitLabGroupDoraMetricsFilterBuilder environmentTiers(final List<GitLabDeploymentTier> environmentTiers) {
        this.environmentTiers = environmentTiers;
        return this;
    }

    public GitLabGroupDoraMetricsFilter build() {
        return new GitLabGroupDoraMetricsFilter(startDate, endDate, interval, environmentTiers);
    }
}
