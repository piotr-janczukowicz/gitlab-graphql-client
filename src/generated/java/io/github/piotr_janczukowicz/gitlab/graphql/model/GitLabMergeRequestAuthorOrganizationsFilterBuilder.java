package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestAuthorOrganizationsFilterBuilder {

    private String search;
    private Boolean excludeDefault;
    private GitLabOrganizationState state;
    private Boolean soloOwned;

    private GitLabMergeRequestAuthorOrganizationsFilterBuilder() {}

    public static GitLabMergeRequestAuthorOrganizationsFilterBuilder builder() {
        return new GitLabMergeRequestAuthorOrganizationsFilterBuilder();
    }

    public static GitLabMergeRequestAuthorOrganizationsFilterBuilder builder(final GitLabMergeRequestAuthorOrganizationsFilter from) {
        return new GitLabMergeRequestAuthorOrganizationsFilterBuilder()
                .search(from.search())
                .excludeDefault(from.excludeDefault())
                .state(from.state())
                .soloOwned(from.soloOwned());
    }

    public GitLabMergeRequestAuthorOrganizationsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabMergeRequestAuthorOrganizationsFilterBuilder excludeDefault(final Boolean excludeDefault) {
        this.excludeDefault = excludeDefault;
        return this;
    }

    public GitLabMergeRequestAuthorOrganizationsFilterBuilder state(final GitLabOrganizationState state) {
        this.state = state;
        return this;
    }

    public GitLabMergeRequestAuthorOrganizationsFilterBuilder soloOwned(final Boolean soloOwned) {
        this.soloOwned = soloOwned;
        return this;
    }

    public GitLabMergeRequestAuthorOrganizationsFilter build() {
        return new GitLabMergeRequestAuthorOrganizationsFilter(search, excludeDefault, state, soloOwned);
    }
}
