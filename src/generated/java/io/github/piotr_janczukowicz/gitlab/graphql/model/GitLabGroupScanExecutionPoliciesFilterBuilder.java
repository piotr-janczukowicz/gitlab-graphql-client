package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupScanExecutionPoliciesFilterBuilder {

    private List<GitLabSecurityReportTypeEnum> actionScanTypes;
    private GitLabSecurityPolicyRelationType relationship;
    private Boolean includeUnscoped;
    private Boolean deduplicatePolicies;

    private GitLabGroupScanExecutionPoliciesFilterBuilder() {}

    public static GitLabGroupScanExecutionPoliciesFilterBuilder builder() {
        return new GitLabGroupScanExecutionPoliciesFilterBuilder();
    }

    public static GitLabGroupScanExecutionPoliciesFilterBuilder builder(final GitLabGroupScanExecutionPoliciesFilter from) {
        return new GitLabGroupScanExecutionPoliciesFilterBuilder()
                .actionScanTypes(from.actionScanTypes())
                .relationship(from.relationship())
                .includeUnscoped(from.includeUnscoped())
                .deduplicatePolicies(from.deduplicatePolicies());
    }

    public GitLabGroupScanExecutionPoliciesFilterBuilder actionScanTypes(final List<GitLabSecurityReportTypeEnum> actionScanTypes) {
        this.actionScanTypes = actionScanTypes;
        return this;
    }

    public GitLabGroupScanExecutionPoliciesFilterBuilder relationship(final GitLabSecurityPolicyRelationType relationship) {
        this.relationship = relationship;
        return this;
    }

    public GitLabGroupScanExecutionPoliciesFilterBuilder includeUnscoped(final Boolean includeUnscoped) {
        this.includeUnscoped = includeUnscoped;
        return this;
    }

    public GitLabGroupScanExecutionPoliciesFilterBuilder deduplicatePolicies(final Boolean deduplicatePolicies) {
        this.deduplicatePolicies = deduplicatePolicies;
        return this;
    }

    public GitLabGroupScanExecutionPoliciesFilter build() {
        return new GitLabGroupScanExecutionPoliciesFilter(actionScanTypes, relationship, includeUnscoped, deduplicatePolicies);
    }
}
