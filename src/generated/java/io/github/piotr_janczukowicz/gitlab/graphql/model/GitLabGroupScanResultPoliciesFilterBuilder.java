package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupScanResultPoliciesFilterBuilder {

    private GitLabSecurityPolicyRelationType relationship;
    private Boolean includeUnscoped;
    private Boolean deduplicatePolicies;

    private GitLabGroupScanResultPoliciesFilterBuilder() {}

    public static GitLabGroupScanResultPoliciesFilterBuilder builder() {
        return new GitLabGroupScanResultPoliciesFilterBuilder();
    }

    public static GitLabGroupScanResultPoliciesFilterBuilder builder(final GitLabGroupScanResultPoliciesFilter from) {
        return new GitLabGroupScanResultPoliciesFilterBuilder()
                .relationship(from.relationship())
                .includeUnscoped(from.includeUnscoped())
                .deduplicatePolicies(from.deduplicatePolicies());
    }

    public GitLabGroupScanResultPoliciesFilterBuilder relationship(final GitLabSecurityPolicyRelationType relationship) {
        this.relationship = relationship;
        return this;
    }

    public GitLabGroupScanResultPoliciesFilterBuilder includeUnscoped(final Boolean includeUnscoped) {
        this.includeUnscoped = includeUnscoped;
        return this;
    }

    public GitLabGroupScanResultPoliciesFilterBuilder deduplicatePolicies(final Boolean deduplicatePolicies) {
        this.deduplicatePolicies = deduplicatePolicies;
        return this;
    }

    public GitLabGroupScanResultPoliciesFilter build() {
        return new GitLabGroupScanResultPoliciesFilter(relationship, includeUnscoped, deduplicatePolicies);
    }
}
