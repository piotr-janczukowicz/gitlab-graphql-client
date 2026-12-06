package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAlertManagementAlertNotesFilterBuilder {

    private GitLabNotesFilterType filter;

    private GitLabAlertManagementAlertNotesFilterBuilder() {}

    public static GitLabAlertManagementAlertNotesFilterBuilder builder() {
        return new GitLabAlertManagementAlertNotesFilterBuilder();
    }

    public static GitLabAlertManagementAlertNotesFilterBuilder builder(final GitLabAlertManagementAlertNotesFilter from) {
        return new GitLabAlertManagementAlertNotesFilterBuilder()
                .filter(from.filter());
    }

    public GitLabAlertManagementAlertNotesFilterBuilder filter(final GitLabNotesFilterType filter) {
        this.filter = filter;
        return this;
    }

    public GitLabAlertManagementAlertNotesFilter build() {
        return new GitLabAlertManagementAlertNotesFilter(filter);
    }
}
