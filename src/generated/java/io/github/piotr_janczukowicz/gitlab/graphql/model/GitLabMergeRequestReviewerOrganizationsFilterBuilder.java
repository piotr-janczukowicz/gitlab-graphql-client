package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestReviewerOrganizationsFilterBuilder {

    private String search;
    private Boolean excludeDefault;
    private GitLabOrganizationState state;
    private Boolean soloOwned;

    private GitLabMergeRequestReviewerOrganizationsFilterBuilder() {}

    public static GitLabMergeRequestReviewerOrganizationsFilterBuilder builder() {
        return new GitLabMergeRequestReviewerOrganizationsFilterBuilder();
    }

    public static GitLabMergeRequestReviewerOrganizationsFilterBuilder builder(final GitLabMergeRequestReviewerOrganizationsFilter from) {
        return new GitLabMergeRequestReviewerOrganizationsFilterBuilder()
                .search(from.search())
                .excludeDefault(from.excludeDefault())
                .state(from.state())
                .soloOwned(from.soloOwned());
    }

    public GitLabMergeRequestReviewerOrganizationsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabMergeRequestReviewerOrganizationsFilterBuilder excludeDefault(final Boolean excludeDefault) {
        this.excludeDefault = excludeDefault;
        return this;
    }

    public GitLabMergeRequestReviewerOrganizationsFilterBuilder state(final GitLabOrganizationState state) {
        this.state = state;
        return this;
    }

    public GitLabMergeRequestReviewerOrganizationsFilterBuilder soloOwned(final Boolean soloOwned) {
        this.soloOwned = soloOwned;
        return this;
    }

    public GitLabMergeRequestReviewerOrganizationsFilter build() {
        return new GitLabMergeRequestReviewerOrganizationsFilter(search, excludeDefault, state, soloOwned);
    }
}
