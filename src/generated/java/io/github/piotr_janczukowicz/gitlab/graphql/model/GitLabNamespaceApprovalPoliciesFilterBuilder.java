package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabNamespaceApprovalPoliciesFilterBuilder {

    private GitLabSecurityPolicyRelationType relationship;
    private Boolean includeUnscoped;
    private Boolean deduplicatePolicies;

    private GitLabNamespaceApprovalPoliciesFilterBuilder() {}

    public static GitLabNamespaceApprovalPoliciesFilterBuilder builder() {
        return new GitLabNamespaceApprovalPoliciesFilterBuilder();
    }

    public static GitLabNamespaceApprovalPoliciesFilterBuilder builder(final GitLabNamespaceApprovalPoliciesFilter from) {
        return new GitLabNamespaceApprovalPoliciesFilterBuilder()
                .relationship(from.relationship())
                .includeUnscoped(from.includeUnscoped())
                .deduplicatePolicies(from.deduplicatePolicies());
    }

    public GitLabNamespaceApprovalPoliciesFilterBuilder relationship(final GitLabSecurityPolicyRelationType relationship) {
        this.relationship = relationship;
        return this;
    }

    public GitLabNamespaceApprovalPoliciesFilterBuilder includeUnscoped(final Boolean includeUnscoped) {
        this.includeUnscoped = includeUnscoped;
        return this;
    }

    public GitLabNamespaceApprovalPoliciesFilterBuilder deduplicatePolicies(final Boolean deduplicatePolicies) {
        this.deduplicatePolicies = deduplicatePolicies;
        return this;
    }

    public GitLabNamespaceApprovalPoliciesFilter build() {
        return new GitLabNamespaceApprovalPoliciesFilter(relationship, includeUnscoped, deduplicatePolicies);
    }
}
