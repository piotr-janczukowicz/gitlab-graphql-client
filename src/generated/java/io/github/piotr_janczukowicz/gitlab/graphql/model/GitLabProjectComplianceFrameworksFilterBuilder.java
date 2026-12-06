package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectComplianceFrameworksFilterBuilder {

    private GitLabComplianceFrameworkSort sort;

    private GitLabProjectComplianceFrameworksFilterBuilder() {}

    public static GitLabProjectComplianceFrameworksFilterBuilder builder() {
        return new GitLabProjectComplianceFrameworksFilterBuilder();
    }

    public static GitLabProjectComplianceFrameworksFilterBuilder builder(final GitLabProjectComplianceFrameworksFilter from) {
        return new GitLabProjectComplianceFrameworksFilterBuilder()
                .sort(from.sort());
    }

    public GitLabProjectComplianceFrameworksFilterBuilder sort(final GitLabComplianceFrameworkSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectComplianceFrameworksFilter build() {
        return new GitLabProjectComplianceFrameworksFilter(sort);
    }
}
