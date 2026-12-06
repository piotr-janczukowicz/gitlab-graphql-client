package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabSecurityMetricsVulnerabilitiesOverTimeFilterBuilder {

    private List<GitLabVulnerabilitySeverity> severity;

    private GitLabSecurityMetricsVulnerabilitiesOverTimeFilterBuilder() {}

    public static GitLabSecurityMetricsVulnerabilitiesOverTimeFilterBuilder builder() {
        return new GitLabSecurityMetricsVulnerabilitiesOverTimeFilterBuilder();
    }

    public static GitLabSecurityMetricsVulnerabilitiesOverTimeFilterBuilder builder(final GitLabSecurityMetricsVulnerabilitiesOverTimeFilter from) {
        return new GitLabSecurityMetricsVulnerabilitiesOverTimeFilterBuilder()
                .severity(from.severity());
    }

    public GitLabSecurityMetricsVulnerabilitiesOverTimeFilterBuilder severity(final List<GitLabVulnerabilitySeverity> severity) {
        this.severity = severity;
        return this;
    }

    public GitLabSecurityMetricsVulnerabilitiesOverTimeFilter build() {
        return new GitLabSecurityMetricsVulnerabilitiesOverTimeFilter(severity);
    }
}
