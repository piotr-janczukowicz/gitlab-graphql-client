package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCurrentUserWorkItemPreferencesFilterBuilder {

    private String workItemTypeId;

    private GitLabCurrentUserWorkItemPreferencesFilterBuilder() {}

    public static GitLabCurrentUserWorkItemPreferencesFilterBuilder builder() {
        return new GitLabCurrentUserWorkItemPreferencesFilterBuilder();
    }

    public static GitLabCurrentUserWorkItemPreferencesFilterBuilder builder(final GitLabCurrentUserWorkItemPreferencesFilter from) {
        return new GitLabCurrentUserWorkItemPreferencesFilterBuilder()
                .workItemTypeId(from.workItemTypeId());
    }

    public GitLabCurrentUserWorkItemPreferencesFilterBuilder workItemTypeId(final String workItemTypeId) {
        this.workItemTypeId = workItemTypeId;
        return this;
    }

    public GitLabCurrentUserWorkItemPreferencesFilter build() {
        return new GitLabCurrentUserWorkItemPreferencesFilter(workItemTypeId);
    }
}
