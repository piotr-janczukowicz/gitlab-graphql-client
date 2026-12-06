package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabNamespacePipelineExecutionPoliciesFilterBuilder {

    private GitLabSecurityPolicyRelationType relationship;
    private Boolean includeUnscoped;
    private Boolean deduplicatePolicies;

    private GitLabNamespacePipelineExecutionPoliciesFilterBuilder() {}

    public static GitLabNamespacePipelineExecutionPoliciesFilterBuilder builder() {
        return new GitLabNamespacePipelineExecutionPoliciesFilterBuilder();
    }

    public static GitLabNamespacePipelineExecutionPoliciesFilterBuilder builder(final GitLabNamespacePipelineExecutionPoliciesFilter from) {
        return new GitLabNamespacePipelineExecutionPoliciesFilterBuilder()
                .relationship(from.relationship())
                .includeUnscoped(from.includeUnscoped())
                .deduplicatePolicies(from.deduplicatePolicies());
    }

    public GitLabNamespacePipelineExecutionPoliciesFilterBuilder relationship(final GitLabSecurityPolicyRelationType relationship) {
        this.relationship = relationship;
        return this;
    }

    public GitLabNamespacePipelineExecutionPoliciesFilterBuilder includeUnscoped(final Boolean includeUnscoped) {
        this.includeUnscoped = includeUnscoped;
        return this;
    }

    public GitLabNamespacePipelineExecutionPoliciesFilterBuilder deduplicatePolicies(final Boolean deduplicatePolicies) {
        this.deduplicatePolicies = deduplicatePolicies;
        return this;
    }

    public GitLabNamespacePipelineExecutionPoliciesFilter build() {
        return new GitLabNamespacePipelineExecutionPoliciesFilter(relationship, includeUnscoped, deduplicatePolicies);
    }
}
