package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabRequirementTestReportsFilterBuilder {

    private GitLabSort sort;

    private GitLabRequirementTestReportsFilterBuilder() {}

    public static GitLabRequirementTestReportsFilterBuilder builder() {
        return new GitLabRequirementTestReportsFilterBuilder();
    }

    public static GitLabRequirementTestReportsFilterBuilder builder(final GitLabRequirementTestReportsFilter from) {
        return new GitLabRequirementTestReportsFilterBuilder()
                .sort(from.sort());
    }

    public GitLabRequirementTestReportsFilterBuilder sort(final GitLabSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabRequirementTestReportsFilter build() {
        return new GitLabRequirementTestReportsFilter(sort);
    }
}
