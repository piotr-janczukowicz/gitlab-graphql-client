package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupMergeRequestViolationsFilterBuilder {

    private GitLabComplianceViolationSort sort;
    private GitLabComplianceViolationInput filters;

    private GitLabGroupMergeRequestViolationsFilterBuilder() {}

    public static GitLabGroupMergeRequestViolationsFilterBuilder builder() {
        return new GitLabGroupMergeRequestViolationsFilterBuilder();
    }

    public static GitLabGroupMergeRequestViolationsFilterBuilder builder(final GitLabGroupMergeRequestViolationsFilter from) {
        return new GitLabGroupMergeRequestViolationsFilterBuilder()
                .sort(from.sort())
                .filters(from.filters());
    }

    public GitLabGroupMergeRequestViolationsFilterBuilder sort(final GitLabComplianceViolationSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupMergeRequestViolationsFilterBuilder filters(final GitLabComplianceViolationInput filters) {
        this.filters = filters;
        return this;
    }

    public GitLabGroupMergeRequestViolationsFilter build() {
        return new GitLabGroupMergeRequestViolationsFilter(sort, filters);
    }
}
