package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabSecurityMetricsMttrOverTimeFilterBuilder {

    private List<GitLabVulnerabilitySeverity> severity;

    private GitLabSecurityMetricsMttrOverTimeFilterBuilder() {}

    public static GitLabSecurityMetricsMttrOverTimeFilterBuilder builder() {
        return new GitLabSecurityMetricsMttrOverTimeFilterBuilder();
    }

    public static GitLabSecurityMetricsMttrOverTimeFilterBuilder builder(final GitLabSecurityMetricsMttrOverTimeFilter from) {
        return new GitLabSecurityMetricsMttrOverTimeFilterBuilder()
                .severity(from.severity());
    }

    public GitLabSecurityMetricsMttrOverTimeFilterBuilder severity(final List<GitLabVulnerabilitySeverity> severity) {
        this.severity = severity;
        return this;
    }

    public GitLabSecurityMetricsMttrOverTimeFilter build() {
        return new GitLabSecurityMetricsMttrOverTimeFilter(severity);
    }
}
