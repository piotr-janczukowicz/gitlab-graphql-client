package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabProjectDependencyFirewallRuleActivityFilterBuilder {

    private LocalDate from;
    private LocalDate to;

    private GitLabProjectDependencyFirewallRuleActivityFilterBuilder() {}

    public static GitLabProjectDependencyFirewallRuleActivityFilterBuilder builder() {
        return new GitLabProjectDependencyFirewallRuleActivityFilterBuilder();
    }

    public static GitLabProjectDependencyFirewallRuleActivityFilterBuilder builder(final GitLabProjectDependencyFirewallRuleActivityFilter source) {
        return new GitLabProjectDependencyFirewallRuleActivityFilterBuilder()
                .from(source.from())
                .to(source.to());
    }

    public GitLabProjectDependencyFirewallRuleActivityFilterBuilder from(final LocalDate from) {
        this.from = from;
        return this;
    }

    public GitLabProjectDependencyFirewallRuleActivityFilterBuilder to(final LocalDate to) {
        this.to = to;
        return this;
    }

    public GitLabProjectDependencyFirewallRuleActivityFilter build() {
        return new GitLabProjectDependencyFirewallRuleActivityFilter(from, to);
    }
}
