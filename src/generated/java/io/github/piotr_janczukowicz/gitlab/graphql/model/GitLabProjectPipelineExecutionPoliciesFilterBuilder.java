package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectPipelineExecutionPoliciesFilterBuilder {

    private GitLabSecurityPolicyRelationType relationship;
    private Boolean includeUnscoped;
    private Boolean deduplicatePolicies;

    private GitLabProjectPipelineExecutionPoliciesFilterBuilder() {}

    public static GitLabProjectPipelineExecutionPoliciesFilterBuilder builder() {
        return new GitLabProjectPipelineExecutionPoliciesFilterBuilder();
    }

    public static GitLabProjectPipelineExecutionPoliciesFilterBuilder builder(final GitLabProjectPipelineExecutionPoliciesFilter from) {
        return new GitLabProjectPipelineExecutionPoliciesFilterBuilder()
                .relationship(from.relationship())
                .includeUnscoped(from.includeUnscoped())
                .deduplicatePolicies(from.deduplicatePolicies());
    }

    public GitLabProjectPipelineExecutionPoliciesFilterBuilder relationship(final GitLabSecurityPolicyRelationType relationship) {
        this.relationship = relationship;
        return this;
    }

    public GitLabProjectPipelineExecutionPoliciesFilterBuilder includeUnscoped(final Boolean includeUnscoped) {
        this.includeUnscoped = includeUnscoped;
        return this;
    }

    public GitLabProjectPipelineExecutionPoliciesFilterBuilder deduplicatePolicies(final Boolean deduplicatePolicies) {
        this.deduplicatePolicies = deduplicatePolicies;
        return this;
    }

    public GitLabProjectPipelineExecutionPoliciesFilter build() {
        return new GitLabProjectPipelineExecutionPoliciesFilter(relationship, includeUnscoped, deduplicatePolicies);
    }
}
