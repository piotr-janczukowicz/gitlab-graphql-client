package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectComplianceViolationNotesFilterBuilder {

    private GitLabNotesFilterType filter;

    private GitLabProjectComplianceViolationNotesFilterBuilder() {}

    public static GitLabProjectComplianceViolationNotesFilterBuilder builder() {
        return new GitLabProjectComplianceViolationNotesFilterBuilder();
    }

    public static GitLabProjectComplianceViolationNotesFilterBuilder builder(final GitLabProjectComplianceViolationNotesFilter from) {
        return new GitLabProjectComplianceViolationNotesFilterBuilder()
                .filter(from.filter());
    }

    public GitLabProjectComplianceViolationNotesFilterBuilder filter(final GitLabNotesFilterType filter) {
        this.filter = filter;
        return this;
    }

    public GitLabProjectComplianceViolationNotesFilter build() {
        return new GitLabProjectComplianceViolationNotesFilter(filter);
    }
}
