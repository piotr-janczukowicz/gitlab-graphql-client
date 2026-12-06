package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupApprovalPoliciesFilterBuilder {

    private GitLabSecurityPolicyRelationType relationship;
    private Boolean includeUnscoped;
    private Boolean deduplicatePolicies;

    private GitLabGroupApprovalPoliciesFilterBuilder() {}

    public static GitLabGroupApprovalPoliciesFilterBuilder builder() {
        return new GitLabGroupApprovalPoliciesFilterBuilder();
    }

    public static GitLabGroupApprovalPoliciesFilterBuilder builder(final GitLabGroupApprovalPoliciesFilter from) {
        return new GitLabGroupApprovalPoliciesFilterBuilder()
                .relationship(from.relationship())
                .includeUnscoped(from.includeUnscoped())
                .deduplicatePolicies(from.deduplicatePolicies());
    }

    public GitLabGroupApprovalPoliciesFilterBuilder relationship(final GitLabSecurityPolicyRelationType relationship) {
        this.relationship = relationship;
        return this;
    }

    public GitLabGroupApprovalPoliciesFilterBuilder includeUnscoped(final Boolean includeUnscoped) {
        this.includeUnscoped = includeUnscoped;
        return this;
    }

    public GitLabGroupApprovalPoliciesFilterBuilder deduplicatePolicies(final Boolean deduplicatePolicies) {
        this.deduplicatePolicies = deduplicatePolicies;
        return this;
    }

    public GitLabGroupApprovalPoliciesFilter build() {
        return new GitLabGroupApprovalPoliciesFilter(relationship, includeUnscoped, deduplicatePolicies);
    }
}
