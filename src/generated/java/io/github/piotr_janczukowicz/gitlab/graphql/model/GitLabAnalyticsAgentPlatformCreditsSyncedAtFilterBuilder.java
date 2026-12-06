package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAnalyticsAgentPlatformCreditsSyncedAtFilterBuilder {

    private GitLabAggregationScopeInput descendantsScope;

    private GitLabAnalyticsAgentPlatformCreditsSyncedAtFilterBuilder() {}

    public static GitLabAnalyticsAgentPlatformCreditsSyncedAtFilterBuilder builder() {
        return new GitLabAnalyticsAgentPlatformCreditsSyncedAtFilterBuilder();
    }

    public static GitLabAnalyticsAgentPlatformCreditsSyncedAtFilterBuilder builder(final GitLabAnalyticsAgentPlatformCreditsSyncedAtFilter from) {
        return new GitLabAnalyticsAgentPlatformCreditsSyncedAtFilterBuilder()
                .descendantsScope(from.descendantsScope());
    }

    public GitLabAnalyticsAgentPlatformCreditsSyncedAtFilterBuilder descendantsScope(final GitLabAggregationScopeInput descendantsScope) {
        this.descendantsScope = descendantsScope;
        return this;
    }

    public GitLabAnalyticsAgentPlatformCreditsSyncedAtFilter build() {
        return new GitLabAnalyticsAgentPlatformCreditsSyncedAtFilter(descendantsScope);
    }
}
