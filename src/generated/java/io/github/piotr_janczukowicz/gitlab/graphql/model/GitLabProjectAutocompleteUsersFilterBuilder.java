package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectAutocompleteUsersFilterBuilder {

    private String search;

    private GitLabProjectAutocompleteUsersFilterBuilder() {}

    public static GitLabProjectAutocompleteUsersFilterBuilder builder() {
        return new GitLabProjectAutocompleteUsersFilterBuilder();
    }

    public static GitLabProjectAutocompleteUsersFilterBuilder builder(final GitLabProjectAutocompleteUsersFilter from) {
        return new GitLabProjectAutocompleteUsersFilterBuilder()
                .search(from.search());
    }

    public GitLabProjectAutocompleteUsersFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabProjectAutocompleteUsersFilter build() {
        return new GitLabProjectAutocompleteUsersFilter(search);
    }
}
