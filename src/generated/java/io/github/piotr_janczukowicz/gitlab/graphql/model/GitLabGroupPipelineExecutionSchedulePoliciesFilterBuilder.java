package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupPipelineExecutionSchedulePoliciesFilterBuilder {

    private GitLabSecurityPolicyRelationType relationship;
    private Boolean includeUnscoped;
    private Boolean deduplicatePolicies;

    private GitLabGroupPipelineExecutionSchedulePoliciesFilterBuilder() {}

    public static GitLabGroupPipelineExecutionSchedulePoliciesFilterBuilder builder() {
        return new GitLabGroupPipelineExecutionSchedulePoliciesFilterBuilder();
    }

    public static GitLabGroupPipelineExecutionSchedulePoliciesFilterBuilder builder(final GitLabGroupPipelineExecutionSchedulePoliciesFilter from) {
        return new GitLabGroupPipelineExecutionSchedulePoliciesFilterBuilder()
                .relationship(from.relationship())
                .includeUnscoped(from.includeUnscoped())
                .deduplicatePolicies(from.deduplicatePolicies());
    }

    public GitLabGroupPipelineExecutionSchedulePoliciesFilterBuilder relationship(final GitLabSecurityPolicyRelationType relationship) {
        this.relationship = relationship;
        return this;
    }

    public GitLabGroupPipelineExecutionSchedulePoliciesFilterBuilder includeUnscoped(final Boolean includeUnscoped) {
        this.includeUnscoped = includeUnscoped;
        return this;
    }

    public GitLabGroupPipelineExecutionSchedulePoliciesFilterBuilder deduplicatePolicies(final Boolean deduplicatePolicies) {
        this.deduplicatePolicies = deduplicatePolicies;
        return this;
    }

    public GitLabGroupPipelineExecutionSchedulePoliciesFilter build() {
        return new GitLabGroupPipelineExecutionSchedulePoliciesFilter(relationship, includeUnscoped, deduplicatePolicies);
    }
}
