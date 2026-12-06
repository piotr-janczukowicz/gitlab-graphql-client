package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSubscriptionUsageUserUsedFlowTypesFilterBuilder {

    private Boolean includeNonBillable;

    private GitLabSubscriptionUsageUserUsedFlowTypesFilterBuilder() {}

    public static GitLabSubscriptionUsageUserUsedFlowTypesFilterBuilder builder() {
        return new GitLabSubscriptionUsageUserUsedFlowTypesFilterBuilder();
    }

    public static GitLabSubscriptionUsageUserUsedFlowTypesFilterBuilder builder(final GitLabSubscriptionUsageUserUsedFlowTypesFilter from) {
        return new GitLabSubscriptionUsageUserUsedFlowTypesFilterBuilder()
                .includeNonBillable(from.includeNonBillable());
    }

    public GitLabSubscriptionUsageUserUsedFlowTypesFilterBuilder includeNonBillable(final Boolean includeNonBillable) {
        this.includeNonBillable = includeNonBillable;
        return this;
    }

    public GitLabSubscriptionUsageUserUsedFlowTypesFilter build() {
        return new GitLabSubscriptionUsageUserUsedFlowTypesFilter(includeNonBillable);
    }
}
