package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupPipelineExecutionPoliciesFilterBuilder {

    private GitLabSecurityPolicyRelationType relationship;
    private Boolean includeUnscoped;
    private Boolean deduplicatePolicies;

    private GitLabGroupPipelineExecutionPoliciesFilterBuilder() {}

    public static GitLabGroupPipelineExecutionPoliciesFilterBuilder builder() {
        return new GitLabGroupPipelineExecutionPoliciesFilterBuilder();
    }

    public static GitLabGroupPipelineExecutionPoliciesFilterBuilder builder(final GitLabGroupPipelineExecutionPoliciesFilter from) {
        return new GitLabGroupPipelineExecutionPoliciesFilterBuilder()
                .relationship(from.relationship())
                .includeUnscoped(from.includeUnscoped())
                .deduplicatePolicies(from.deduplicatePolicies());
    }

    public GitLabGroupPipelineExecutionPoliciesFilterBuilder relationship(final GitLabSecurityPolicyRelationType relationship) {
        this.relationship = relationship;
        return this;
    }

    public GitLabGroupPipelineExecutionPoliciesFilterBuilder includeUnscoped(final Boolean includeUnscoped) {
        this.includeUnscoped = includeUnscoped;
        return this;
    }

    public GitLabGroupPipelineExecutionPoliciesFilterBuilder deduplicatePolicies(final Boolean deduplicatePolicies) {
        this.deduplicatePolicies = deduplicatePolicies;
        return this;
    }

    public GitLabGroupPipelineExecutionPoliciesFilter build() {
        return new GitLabGroupPipelineExecutionPoliciesFilter(relationship, includeUnscoped, deduplicatePolicies);
    }
}
