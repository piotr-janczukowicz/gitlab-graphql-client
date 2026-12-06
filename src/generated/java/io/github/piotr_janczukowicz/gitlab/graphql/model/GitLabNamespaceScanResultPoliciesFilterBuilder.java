package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabNamespaceScanResultPoliciesFilterBuilder {

    private GitLabSecurityPolicyRelationType relationship;
    private Boolean includeUnscoped;
    private Boolean deduplicatePolicies;

    private GitLabNamespaceScanResultPoliciesFilterBuilder() {}

    public static GitLabNamespaceScanResultPoliciesFilterBuilder builder() {
        return new GitLabNamespaceScanResultPoliciesFilterBuilder();
    }

    public static GitLabNamespaceScanResultPoliciesFilterBuilder builder(final GitLabNamespaceScanResultPoliciesFilter from) {
        return new GitLabNamespaceScanResultPoliciesFilterBuilder()
                .relationship(from.relationship())
                .includeUnscoped(from.includeUnscoped())
                .deduplicatePolicies(from.deduplicatePolicies());
    }

    public GitLabNamespaceScanResultPoliciesFilterBuilder relationship(final GitLabSecurityPolicyRelationType relationship) {
        this.relationship = relationship;
        return this;
    }

    public GitLabNamespaceScanResultPoliciesFilterBuilder includeUnscoped(final Boolean includeUnscoped) {
        this.includeUnscoped = includeUnscoped;
        return this;
    }

    public GitLabNamespaceScanResultPoliciesFilterBuilder deduplicatePolicies(final Boolean deduplicatePolicies) {
        this.deduplicatePolicies = deduplicatePolicies;
        return this;
    }

    public GitLabNamespaceScanResultPoliciesFilter build() {
        return new GitLabNamespaceScanResultPoliciesFilter(relationship, includeUnscoped, deduplicatePolicies);
    }
}
