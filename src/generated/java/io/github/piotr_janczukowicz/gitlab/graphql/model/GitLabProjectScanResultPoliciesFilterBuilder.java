package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectScanResultPoliciesFilterBuilder {

    private GitLabSecurityPolicyRelationType relationship;
    private Boolean includeUnscoped;
    private Boolean deduplicatePolicies;

    private GitLabProjectScanResultPoliciesFilterBuilder() {}

    public static GitLabProjectScanResultPoliciesFilterBuilder builder() {
        return new GitLabProjectScanResultPoliciesFilterBuilder();
    }

    public static GitLabProjectScanResultPoliciesFilterBuilder builder(final GitLabProjectScanResultPoliciesFilter from) {
        return new GitLabProjectScanResultPoliciesFilterBuilder()
                .relationship(from.relationship())
                .includeUnscoped(from.includeUnscoped())
                .deduplicatePolicies(from.deduplicatePolicies());
    }

    public GitLabProjectScanResultPoliciesFilterBuilder relationship(final GitLabSecurityPolicyRelationType relationship) {
        this.relationship = relationship;
        return this;
    }

    public GitLabProjectScanResultPoliciesFilterBuilder includeUnscoped(final Boolean includeUnscoped) {
        this.includeUnscoped = includeUnscoped;
        return this;
    }

    public GitLabProjectScanResultPoliciesFilterBuilder deduplicatePolicies(final Boolean deduplicatePolicies) {
        this.deduplicatePolicies = deduplicatePolicies;
        return this;
    }

    public GitLabProjectScanResultPoliciesFilter build() {
        return new GitLabProjectScanResultPoliciesFilter(relationship, includeUnscoped, deduplicatePolicies);
    }
}
