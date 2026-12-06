package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabProjectDependencyFirewallActivitySummaryFilterBuilder {

    private LocalDate from;
    private LocalDate to;

    private GitLabProjectDependencyFirewallActivitySummaryFilterBuilder() {}

    public static GitLabProjectDependencyFirewallActivitySummaryFilterBuilder builder() {
        return new GitLabProjectDependencyFirewallActivitySummaryFilterBuilder();
    }

    public static GitLabProjectDependencyFirewallActivitySummaryFilterBuilder builder(final GitLabProjectDependencyFirewallActivitySummaryFilter source) {
        return new GitLabProjectDependencyFirewallActivitySummaryFilterBuilder()
                .from(source.from())
                .to(source.to());
    }

    public GitLabProjectDependencyFirewallActivitySummaryFilterBuilder from(final LocalDate from) {
        this.from = from;
        return this;
    }

    public GitLabProjectDependencyFirewallActivitySummaryFilterBuilder to(final LocalDate to) {
        this.to = to;
        return this;
    }

    public GitLabProjectDependencyFirewallActivitySummaryFilter build() {
        return new GitLabProjectDependencyFirewallActivitySummaryFilter(from, to);
    }
}
