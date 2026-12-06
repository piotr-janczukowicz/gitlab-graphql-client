package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupProjectComplianceViolationsFilterBuilder {

    private GitLabProjectComplianceViolationFilterInput filters;

    private GitLabGroupProjectComplianceViolationsFilterBuilder() {}

    public static GitLabGroupProjectComplianceViolationsFilterBuilder builder() {
        return new GitLabGroupProjectComplianceViolationsFilterBuilder();
    }

    public static GitLabGroupProjectComplianceViolationsFilterBuilder builder(final GitLabGroupProjectComplianceViolationsFilter from) {
        return new GitLabGroupProjectComplianceViolationsFilterBuilder()
                .filters(from.filters());
    }

    public GitLabGroupProjectComplianceViolationsFilterBuilder filters(final GitLabProjectComplianceViolationFilterInput filters) {
        this.filters = filters;
        return this;
    }

    public GitLabGroupProjectComplianceViolationsFilter build() {
        return new GitLabGroupProjectComplianceViolationsFilter(filters);
    }
}
