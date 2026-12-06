package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestParticipantOrganizationsFilterBuilder {

    private String search;
    private Boolean excludeDefault;
    private GitLabOrganizationState state;
    private Boolean soloOwned;

    private GitLabMergeRequestParticipantOrganizationsFilterBuilder() {}

    public static GitLabMergeRequestParticipantOrganizationsFilterBuilder builder() {
        return new GitLabMergeRequestParticipantOrganizationsFilterBuilder();
    }

    public static GitLabMergeRequestParticipantOrganizationsFilterBuilder builder(final GitLabMergeRequestParticipantOrganizationsFilter from) {
        return new GitLabMergeRequestParticipantOrganizationsFilterBuilder()
                .search(from.search())
                .excludeDefault(from.excludeDefault())
                .state(from.state())
                .soloOwned(from.soloOwned());
    }

    public GitLabMergeRequestParticipantOrganizationsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabMergeRequestParticipantOrganizationsFilterBuilder excludeDefault(final Boolean excludeDefault) {
        this.excludeDefault = excludeDefault;
        return this;
    }

    public GitLabMergeRequestParticipantOrganizationsFilterBuilder state(final GitLabOrganizationState state) {
        this.state = state;
        return this;
    }

    public GitLabMergeRequestParticipantOrganizationsFilterBuilder soloOwned(final Boolean soloOwned) {
        this.soloOwned = soloOwned;
        return this;
    }

    public GitLabMergeRequestParticipantOrganizationsFilter build() {
        return new GitLabMergeRequestParticipantOrganizationsFilter(search, excludeDefault, state, soloOwned);
    }
}
