package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSubscriptionUsageDailyUsageFilterBuilder {

    private Integer limit;
    private GitLabDailyUsageSort sort;

    private GitLabSubscriptionUsageDailyUsageFilterBuilder() {}

    public static GitLabSubscriptionUsageDailyUsageFilterBuilder builder() {
        return new GitLabSubscriptionUsageDailyUsageFilterBuilder();
    }

    public static GitLabSubscriptionUsageDailyUsageFilterBuilder builder(final GitLabSubscriptionUsageDailyUsageFilter from) {
        return new GitLabSubscriptionUsageDailyUsageFilterBuilder()
                .limit(from.limit())
                .sort(from.sort());
    }

    public GitLabSubscriptionUsageDailyUsageFilterBuilder limit(final Integer limit) {
        this.limit = limit;
        return this;
    }

    public GitLabSubscriptionUsageDailyUsageFilterBuilder sort(final GitLabDailyUsageSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabSubscriptionUsageDailyUsageFilter build() {
        return new GitLabSubscriptionUsageDailyUsageFilter(limit, sort);
    }
}
