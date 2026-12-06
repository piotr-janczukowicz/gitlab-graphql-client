package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabQueryCiDedicatedHostedRunnerUsageFilterBuilder {

    private LocalDate billingMonth;
    private Integer year;
    private GitLabGroupingEnum grouping;
    private String runnerId;

    private GitLabQueryCiDedicatedHostedRunnerUsageFilterBuilder() {}

    public static GitLabQueryCiDedicatedHostedRunnerUsageFilterBuilder builder() {
        return new GitLabQueryCiDedicatedHostedRunnerUsageFilterBuilder();
    }

    public static GitLabQueryCiDedicatedHostedRunnerUsageFilterBuilder builder(final GitLabQueryCiDedicatedHostedRunnerUsageFilter from) {
        return new GitLabQueryCiDedicatedHostedRunnerUsageFilterBuilder()
                .billingMonth(from.billingMonth())
                .year(from.year())
                .grouping(from.grouping())
                .runnerId(from.runnerId());
    }

    public GitLabQueryCiDedicatedHostedRunnerUsageFilterBuilder billingMonth(final LocalDate billingMonth) {
        this.billingMonth = billingMonth;
        return this;
    }

    public GitLabQueryCiDedicatedHostedRunnerUsageFilterBuilder year(final Integer year) {
        this.year = year;
        return this;
    }

    public GitLabQueryCiDedicatedHostedRunnerUsageFilterBuilder grouping(final GitLabGroupingEnum grouping) {
        this.grouping = grouping;
        return this;
    }

    public GitLabQueryCiDedicatedHostedRunnerUsageFilterBuilder runnerId(final String runnerId) {
        this.runnerId = runnerId;
        return this;
    }

    public GitLabQueryCiDedicatedHostedRunnerUsageFilter build() {
        return new GitLabQueryCiDedicatedHostedRunnerUsageFilter(billingMonth, year, grouping, runnerId);
    }
}
