package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupBillableMembersCountFilterBuilder {

    private String requestedHostedPlan;

    private GitLabGroupBillableMembersCountFilterBuilder() {}

    public static GitLabGroupBillableMembersCountFilterBuilder builder() {
        return new GitLabGroupBillableMembersCountFilterBuilder();
    }

    public static GitLabGroupBillableMembersCountFilterBuilder builder(final GitLabGroupBillableMembersCountFilter from) {
        return new GitLabGroupBillableMembersCountFilterBuilder()
                .requestedHostedPlan(from.requestedHostedPlan());
    }

    public GitLabGroupBillableMembersCountFilterBuilder requestedHostedPlan(final String requestedHostedPlan) {
        this.requestedHostedPlan = requestedHostedPlan;
        return this;
    }

    public GitLabGroupBillableMembersCountFilter build() {
        return new GitLabGroupBillableMembersCountFilter(requestedHostedPlan);
    }
}
