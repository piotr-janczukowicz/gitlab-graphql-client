package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectPipelineExecutionSchedulePoliciesFilterBuilder {

    private GitLabSecurityPolicyRelationType relationship;
    private Boolean includeUnscoped;
    private Boolean deduplicatePolicies;

    private GitLabProjectPipelineExecutionSchedulePoliciesFilterBuilder() {}

    public static GitLabProjectPipelineExecutionSchedulePoliciesFilterBuilder builder() {
        return new GitLabProjectPipelineExecutionSchedulePoliciesFilterBuilder();
    }

    public static GitLabProjectPipelineExecutionSchedulePoliciesFilterBuilder builder(final GitLabProjectPipelineExecutionSchedulePoliciesFilter from) {
        return new GitLabProjectPipelineExecutionSchedulePoliciesFilterBuilder()
                .relationship(from.relationship())
                .includeUnscoped(from.includeUnscoped())
                .deduplicatePolicies(from.deduplicatePolicies());
    }

    public GitLabProjectPipelineExecutionSchedulePoliciesFilterBuilder relationship(final GitLabSecurityPolicyRelationType relationship) {
        this.relationship = relationship;
        return this;
    }

    public GitLabProjectPipelineExecutionSchedulePoliciesFilterBuilder includeUnscoped(final Boolean includeUnscoped) {
        this.includeUnscoped = includeUnscoped;
        return this;
    }

    public GitLabProjectPipelineExecutionSchedulePoliciesFilterBuilder deduplicatePolicies(final Boolean deduplicatePolicies) {
        this.deduplicatePolicies = deduplicatePolicies;
        return this;
    }

    public GitLabProjectPipelineExecutionSchedulePoliciesFilter build() {
        return new GitLabProjectPipelineExecutionSchedulePoliciesFilter(relationship, includeUnscoped, deduplicatePolicies);
    }
}
