package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupAutocompleteUsersFilterBuilder {

    private String search;

    private GitLabGroupAutocompleteUsersFilterBuilder() {}

    public static GitLabGroupAutocompleteUsersFilterBuilder builder() {
        return new GitLabGroupAutocompleteUsersFilterBuilder();
    }

    public static GitLabGroupAutocompleteUsersFilterBuilder builder(final GitLabGroupAutocompleteUsersFilter from) {
        return new GitLabGroupAutocompleteUsersFilterBuilder()
                .search(from.search());
    }

    public GitLabGroupAutocompleteUsersFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupAutocompleteUsersFilter build() {
        return new GitLabGroupAutocompleteUsersFilter(search);
    }
}
