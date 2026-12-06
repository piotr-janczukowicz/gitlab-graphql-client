package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectScanExecutionPoliciesFilterBuilder {

    private List<GitLabSecurityReportTypeEnum> actionScanTypes;
    private GitLabSecurityPolicyRelationType relationship;
    private Boolean includeUnscoped;
    private Boolean deduplicatePolicies;

    private GitLabProjectScanExecutionPoliciesFilterBuilder() {}

    public static GitLabProjectScanExecutionPoliciesFilterBuilder builder() {
        return new GitLabProjectScanExecutionPoliciesFilterBuilder();
    }

    public static GitLabProjectScanExecutionPoliciesFilterBuilder builder(final GitLabProjectScanExecutionPoliciesFilter from) {
        return new GitLabProjectScanExecutionPoliciesFilterBuilder()
                .actionScanTypes(from.actionScanTypes())
                .relationship(from.relationship())
                .includeUnscoped(from.includeUnscoped())
                .deduplicatePolicies(from.deduplicatePolicies());
    }

    public GitLabProjectScanExecutionPoliciesFilterBuilder actionScanTypes(final List<GitLabSecurityReportTypeEnum> actionScanTypes) {
        this.actionScanTypes = actionScanTypes;
        return this;
    }

    public GitLabProjectScanExecutionPoliciesFilterBuilder relationship(final GitLabSecurityPolicyRelationType relationship) {
        this.relationship = relationship;
        return this;
    }

    public GitLabProjectScanExecutionPoliciesFilterBuilder includeUnscoped(final Boolean includeUnscoped) {
        this.includeUnscoped = includeUnscoped;
        return this;
    }

    public GitLabProjectScanExecutionPoliciesFilterBuilder deduplicatePolicies(final Boolean deduplicatePolicies) {
        this.deduplicatePolicies = deduplicatePolicies;
        return this;
    }

    public GitLabProjectScanExecutionPoliciesFilter build() {
        return new GitLabProjectScanExecutionPoliciesFilter(actionScanTypes, relationship, includeUnscoped, deduplicatePolicies);
    }
}
