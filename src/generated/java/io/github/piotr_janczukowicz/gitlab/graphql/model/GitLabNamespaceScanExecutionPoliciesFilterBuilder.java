package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabNamespaceScanExecutionPoliciesFilterBuilder {

    private List<GitLabSecurityReportTypeEnum> actionScanTypes;
    private GitLabSecurityPolicyRelationType relationship;
    private Boolean includeUnscoped;
    private Boolean deduplicatePolicies;

    private GitLabNamespaceScanExecutionPoliciesFilterBuilder() {}

    public static GitLabNamespaceScanExecutionPoliciesFilterBuilder builder() {
        return new GitLabNamespaceScanExecutionPoliciesFilterBuilder();
    }

    public static GitLabNamespaceScanExecutionPoliciesFilterBuilder builder(final GitLabNamespaceScanExecutionPoliciesFilter from) {
        return new GitLabNamespaceScanExecutionPoliciesFilterBuilder()
                .actionScanTypes(from.actionScanTypes())
                .relationship(from.relationship())
                .includeUnscoped(from.includeUnscoped())
                .deduplicatePolicies(from.deduplicatePolicies());
    }

    public GitLabNamespaceScanExecutionPoliciesFilterBuilder actionScanTypes(final List<GitLabSecurityReportTypeEnum> actionScanTypes) {
        this.actionScanTypes = actionScanTypes;
        return this;
    }

    public GitLabNamespaceScanExecutionPoliciesFilterBuilder relationship(final GitLabSecurityPolicyRelationType relationship) {
        this.relationship = relationship;
        return this;
    }

    public GitLabNamespaceScanExecutionPoliciesFilterBuilder includeUnscoped(final Boolean includeUnscoped) {
        this.includeUnscoped = includeUnscoped;
        return this;
    }

    public GitLabNamespaceScanExecutionPoliciesFilterBuilder deduplicatePolicies(final Boolean deduplicatePolicies) {
        this.deduplicatePolicies = deduplicatePolicies;
        return this;
    }

    public GitLabNamespaceScanExecutionPoliciesFilter build() {
        return new GitLabNamespaceScanExecutionPoliciesFilter(actionScanTypes, relationship, includeUnscoped, deduplicatePolicies);
    }
}
