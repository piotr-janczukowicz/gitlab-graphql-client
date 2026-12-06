package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabDoraMetricsFilterBuilder {

    private LocalDate startDate;
    private LocalDate endDate;
    private GitLabDoraMetricBucketingInterval interval;
    private List<GitLabDeploymentTier> environmentTiers;

    private GitLabDoraMetricsFilterBuilder() {}

    public static GitLabDoraMetricsFilterBuilder builder() {
        return new GitLabDoraMetricsFilterBuilder();
    }

    public static GitLabDoraMetricsFilterBuilder builder(final GitLabDoraMetricsFilter from) {
        return new GitLabDoraMetricsFilterBuilder()
                .startDate(from.startDate())
                .endDate(from.endDate())
                .interval(from.interval())
                .environmentTiers(from.environmentTiers());
    }

    public GitLabDoraMetricsFilterBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabDoraMetricsFilterBuilder endDate(final LocalDate endDate) {
        this.endDate = endDate;
        return this;
    }

    public GitLabDoraMetricsFilterBuilder interval(final GitLabDoraMetricBucketingInterval interval) {
        this.interval = interval;
        return this;
    }

    public GitLabDoraMetricsFilterBuilder environmentTiers(final List<GitLabDeploymentTier> environmentTiers) {
        this.environmentTiers = environmentTiers;
        return this;
    }

    public GitLabDoraMetricsFilter build() {
        return new GitLabDoraMetricsFilter(startDate, endDate, interval, environmentTiers);
    }
}
