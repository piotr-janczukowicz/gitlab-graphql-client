package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabNamespacePipelineExecutionSchedulePoliciesFilterBuilder {

    private GitLabSecurityPolicyRelationType relationship;
    private Boolean includeUnscoped;
    private Boolean deduplicatePolicies;

    private GitLabNamespacePipelineExecutionSchedulePoliciesFilterBuilder() {}

    public static GitLabNamespacePipelineExecutionSchedulePoliciesFilterBuilder builder() {
        return new GitLabNamespacePipelineExecutionSchedulePoliciesFilterBuilder();
    }

    public static GitLabNamespacePipelineExecutionSchedulePoliciesFilterBuilder builder(final GitLabNamespacePipelineExecutionSchedulePoliciesFilter from) {
        return new GitLabNamespacePipelineExecutionSchedulePoliciesFilterBuilder()
                .relationship(from.relationship())
                .includeUnscoped(from.includeUnscoped())
                .deduplicatePolicies(from.deduplicatePolicies());
    }

    public GitLabNamespacePipelineExecutionSchedulePoliciesFilterBuilder relationship(final GitLabSecurityPolicyRelationType relationship) {
        this.relationship = relationship;
        return this;
    }

    public GitLabNamespacePipelineExecutionSchedulePoliciesFilterBuilder includeUnscoped(final Boolean includeUnscoped) {
        this.includeUnscoped = includeUnscoped;
        return this;
    }

    public GitLabNamespacePipelineExecutionSchedulePoliciesFilterBuilder deduplicatePolicies(final Boolean deduplicatePolicies) {
        this.deduplicatePolicies = deduplicatePolicies;
        return this;
    }

    public GitLabNamespacePipelineExecutionSchedulePoliciesFilter build() {
        return new GitLabNamespacePipelineExecutionSchedulePoliciesFilter(relationship, includeUnscoped, deduplicatePolicies);
    }
}
