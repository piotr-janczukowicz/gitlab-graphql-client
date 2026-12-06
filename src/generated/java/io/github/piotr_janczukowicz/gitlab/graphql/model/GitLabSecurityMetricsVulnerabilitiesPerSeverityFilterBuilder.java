package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabSecurityMetricsVulnerabilitiesPerSeverityFilterBuilder {

    private LocalDate startDate;
    private LocalDate endDate;

    private GitLabSecurityMetricsVulnerabilitiesPerSeverityFilterBuilder() {}

    public static GitLabSecurityMetricsVulnerabilitiesPerSeverityFilterBuilder builder() {
        return new GitLabSecurityMetricsVulnerabilitiesPerSeverityFilterBuilder();
    }

    public static GitLabSecurityMetricsVulnerabilitiesPerSeverityFilterBuilder builder(final GitLabSecurityMetricsVulnerabilitiesPerSeverityFilter from) {
        return new GitLabSecurityMetricsVulnerabilitiesPerSeverityFilterBuilder()
                .startDate(from.startDate())
                .endDate(from.endDate());
    }

    public GitLabSecurityMetricsVulnerabilitiesPerSeverityFilterBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabSecurityMetricsVulnerabilitiesPerSeverityFilterBuilder endDate(final LocalDate endDate) {
        this.endDate = endDate;
        return this;
    }

    public GitLabSecurityMetricsVulnerabilitiesPerSeverityFilter build() {
        return new GitLabSecurityMetricsVulnerabilitiesPerSeverityFilter(startDate, endDate);
    }
}
