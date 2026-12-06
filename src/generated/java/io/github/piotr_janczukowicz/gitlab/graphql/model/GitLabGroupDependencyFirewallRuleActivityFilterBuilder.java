package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabGroupDependencyFirewallRuleActivityFilterBuilder {

    private LocalDate from;
    private LocalDate to;

    private GitLabGroupDependencyFirewallRuleActivityFilterBuilder() {}

    public static GitLabGroupDependencyFirewallRuleActivityFilterBuilder builder() {
        return new GitLabGroupDependencyFirewallRuleActivityFilterBuilder();
    }

    public static GitLabGroupDependencyFirewallRuleActivityFilterBuilder builder(final GitLabGroupDependencyFirewallRuleActivityFilter source) {
        return new GitLabGroupDependencyFirewallRuleActivityFilterBuilder()
                .from(source.from())
                .to(source.to());
    }

    public GitLabGroupDependencyFirewallRuleActivityFilterBuilder from(final LocalDate from) {
        this.from = from;
        return this;
    }

    public GitLabGroupDependencyFirewallRuleActivityFilterBuilder to(final LocalDate to) {
        this.to = to;
        return this;
    }

    public GitLabGroupDependencyFirewallRuleActivityFilter build() {
        return new GitLabGroupDependencyFirewallRuleActivityFilter(from, to);
    }
}
