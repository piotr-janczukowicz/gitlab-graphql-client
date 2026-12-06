package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabSecurityMetricsVulnerabilitiesByIdentifierFilterBuilder {

    private List<GitLabVulnerabilitySeverity> severity;

    private GitLabSecurityMetricsVulnerabilitiesByIdentifierFilterBuilder() {}

    public static GitLabSecurityMetricsVulnerabilitiesByIdentifierFilterBuilder builder() {
        return new GitLabSecurityMetricsVulnerabilitiesByIdentifierFilterBuilder();
    }

    public static GitLabSecurityMetricsVulnerabilitiesByIdentifierFilterBuilder builder(final GitLabSecurityMetricsVulnerabilitiesByIdentifierFilter from) {
        return new GitLabSecurityMetricsVulnerabilitiesByIdentifierFilterBuilder()
                .severity(from.severity());
    }

    public GitLabSecurityMetricsVulnerabilitiesByIdentifierFilterBuilder severity(final List<GitLabVulnerabilitySeverity> severity) {
        this.severity = severity;
        return this;
    }

    public GitLabSecurityMetricsVulnerabilitiesByIdentifierFilter build() {
        return new GitLabSecurityMetricsVulnerabilitiesByIdentifierFilter(severity);
    }
}
