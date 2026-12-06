package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectMergeRequestViolationsFilterBuilder {

    private GitLabComplianceViolationSort sort;
    private GitLabComplianceViolationProjectInput filters;

    private GitLabProjectMergeRequestViolationsFilterBuilder() {}

    public static GitLabProjectMergeRequestViolationsFilterBuilder builder() {
        return new GitLabProjectMergeRequestViolationsFilterBuilder();
    }

    public static GitLabProjectMergeRequestViolationsFilterBuilder builder(final GitLabProjectMergeRequestViolationsFilter from) {
        return new GitLabProjectMergeRequestViolationsFilterBuilder()
                .sort(from.sort())
                .filters(from.filters());
    }

    public GitLabProjectMergeRequestViolationsFilterBuilder sort(final GitLabComplianceViolationSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectMergeRequestViolationsFilterBuilder filters(final GitLabComplianceViolationProjectInput filters) {
        this.filters = filters;
        return this;
    }

    public GitLabProjectMergeRequestViolationsFilter build() {
        return new GitLabProjectMergeRequestViolationsFilter(sort, filters);
    }
}
