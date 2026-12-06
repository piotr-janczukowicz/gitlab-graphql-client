package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectComplianceControlStatusFilterBuilder {

    private GitLabProjectComplianceControlStatusInput filters;

    private GitLabProjectComplianceControlStatusFilterBuilder() {}

    public static GitLabProjectComplianceControlStatusFilterBuilder builder() {
        return new GitLabProjectComplianceControlStatusFilterBuilder();
    }

    public static GitLabProjectComplianceControlStatusFilterBuilder builder(final GitLabProjectComplianceControlStatusFilter from) {
        return new GitLabProjectComplianceControlStatusFilterBuilder()
                .filters(from.filters());
    }

    public GitLabProjectComplianceControlStatusFilterBuilder filters(final GitLabProjectComplianceControlStatusInput filters) {
        this.filters = filters;
        return this;
    }

    public GitLabProjectComplianceControlStatusFilter build() {
        return new GitLabProjectComplianceControlStatusFilter(filters);
    }
}
