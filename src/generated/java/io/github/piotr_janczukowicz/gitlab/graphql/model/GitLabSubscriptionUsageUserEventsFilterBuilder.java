package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabSubscriptionUsageUserEventsFilterBuilder {

    private List<String> flowTypes;
    private Boolean includeNonBillable;

    private GitLabSubscriptionUsageUserEventsFilterBuilder() {}

    public static GitLabSubscriptionUsageUserEventsFilterBuilder builder() {
        return new GitLabSubscriptionUsageUserEventsFilterBuilder();
    }

    public static GitLabSubscriptionUsageUserEventsFilterBuilder builder(final GitLabSubscriptionUsageUserEventsFilter from) {
        return new GitLabSubscriptionUsageUserEventsFilterBuilder()
                .flowTypes(from.flowTypes())
                .includeNonBillable(from.includeNonBillable());
    }

    public GitLabSubscriptionUsageUserEventsFilterBuilder flowTypes(final List<String> flowTypes) {
        this.flowTypes = flowTypes;
        return this;
    }

    public GitLabSubscriptionUsageUserEventsFilterBuilder includeNonBillable(final Boolean includeNonBillable) {
        this.includeNonBillable = includeNonBillable;
        return this;
    }

    public GitLabSubscriptionUsageUserEventsFilter build() {
        return new GitLabSubscriptionUsageUserEventsFilter(flowTypes, includeNonBillable);
    }
}
