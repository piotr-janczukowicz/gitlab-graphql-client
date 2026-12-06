package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupSavedRepliesFilterBuilder {

    private Boolean includeAncestorGroups;

    private GitLabGroupSavedRepliesFilterBuilder() {}

    public static GitLabGroupSavedRepliesFilterBuilder builder() {
        return new GitLabGroupSavedRepliesFilterBuilder();
    }

    public static GitLabGroupSavedRepliesFilterBuilder builder(final GitLabGroupSavedRepliesFilter from) {
        return new GitLabGroupSavedRepliesFilterBuilder()
                .includeAncestorGroups(from.includeAncestorGroups());
    }

    public GitLabGroupSavedRepliesFilterBuilder includeAncestorGroups(final Boolean includeAncestorGroups) {
        this.includeAncestorGroups = includeAncestorGroups;
        return this;
    }

    public GitLabGroupSavedRepliesFilter build() {
        return new GitLabGroupSavedRepliesFilter(includeAncestorGroups);
    }
}
