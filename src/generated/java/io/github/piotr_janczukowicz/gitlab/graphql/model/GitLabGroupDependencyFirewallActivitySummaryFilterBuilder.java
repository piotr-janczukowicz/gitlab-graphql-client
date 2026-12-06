package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabGroupDependencyFirewallActivitySummaryFilterBuilder {

    private LocalDate from;
    private LocalDate to;

    private GitLabGroupDependencyFirewallActivitySummaryFilterBuilder() {}

    public static GitLabGroupDependencyFirewallActivitySummaryFilterBuilder builder() {
        return new GitLabGroupDependencyFirewallActivitySummaryFilterBuilder();
    }

    public static GitLabGroupDependencyFirewallActivitySummaryFilterBuilder builder(final GitLabGroupDependencyFirewallActivitySummaryFilter source) {
        return new GitLabGroupDependencyFirewallActivitySummaryFilterBuilder()
                .from(source.from())
                .to(source.to());
    }

    public GitLabGroupDependencyFirewallActivitySummaryFilterBuilder from(final LocalDate from) {
        this.from = from;
        return this;
    }

    public GitLabGroupDependencyFirewallActivitySummaryFilterBuilder to(final LocalDate to) {
        this.to = to;
        return this;
    }

    public GitLabGroupDependencyFirewallActivitySummaryFilter build() {
        return new GitLabGroupDependencyFirewallActivitySummaryFilter(from, to);
    }
}
