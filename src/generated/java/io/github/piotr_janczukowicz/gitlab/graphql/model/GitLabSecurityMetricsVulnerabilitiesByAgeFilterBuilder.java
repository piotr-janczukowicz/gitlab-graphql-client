package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabSecurityMetricsVulnerabilitiesByAgeFilterBuilder {

    private List<GitLabVulnerabilitySeverity> severity;

    private GitLabSecurityMetricsVulnerabilitiesByAgeFilterBuilder() {}

    public static GitLabSecurityMetricsVulnerabilitiesByAgeFilterBuilder builder() {
        return new GitLabSecurityMetricsVulnerabilitiesByAgeFilterBuilder();
    }

    public static GitLabSecurityMetricsVulnerabilitiesByAgeFilterBuilder builder(final GitLabSecurityMetricsVulnerabilitiesByAgeFilter from) {
        return new GitLabSecurityMetricsVulnerabilitiesByAgeFilterBuilder()
                .severity(from.severity());
    }

    public GitLabSecurityMetricsVulnerabilitiesByAgeFilterBuilder severity(final List<GitLabVulnerabilitySeverity> severity) {
        this.severity = severity;
        return this;
    }

    public GitLabSecurityMetricsVulnerabilitiesByAgeFilter build() {
        return new GitLabSecurityMetricsVulnerabilitiesByAgeFilter(severity);
    }
}
