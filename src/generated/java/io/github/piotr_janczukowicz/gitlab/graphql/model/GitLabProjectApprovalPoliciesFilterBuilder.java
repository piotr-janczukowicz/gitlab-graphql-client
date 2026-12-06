package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectApprovalPoliciesFilterBuilder {

    private GitLabSecurityPolicyRelationType relationship;
    private Boolean includeUnscoped;
    private Boolean deduplicatePolicies;

    private GitLabProjectApprovalPoliciesFilterBuilder() {}

    public static GitLabProjectApprovalPoliciesFilterBuilder builder() {
        return new GitLabProjectApprovalPoliciesFilterBuilder();
    }

    public static GitLabProjectApprovalPoliciesFilterBuilder builder(final GitLabProjectApprovalPoliciesFilter from) {
        return new GitLabProjectApprovalPoliciesFilterBuilder()
                .relationship(from.relationship())
                .includeUnscoped(from.includeUnscoped())
                .deduplicatePolicies(from.deduplicatePolicies());
    }

    public GitLabProjectApprovalPoliciesFilterBuilder relationship(final GitLabSecurityPolicyRelationType relationship) {
        this.relationship = relationship;
        return this;
    }

    public GitLabProjectApprovalPoliciesFilterBuilder includeUnscoped(final Boolean includeUnscoped) {
        this.includeUnscoped = includeUnscoped;
        return this;
    }

    public GitLabProjectApprovalPoliciesFilterBuilder deduplicatePolicies(final Boolean deduplicatePolicies) {
        this.deduplicatePolicies = deduplicatePolicies;
        return this;
    }

    public GitLabProjectApprovalPoliciesFilter build() {
        return new GitLabProjectApprovalPoliciesFilter(relationship, includeUnscoped, deduplicatePolicies);
    }
}
