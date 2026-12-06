package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestAssigneeOrganizationsFilterBuilder {

    private String search;
    private Boolean excludeDefault;
    private GitLabOrganizationState state;
    private Boolean soloOwned;

    private GitLabMergeRequestAssigneeOrganizationsFilterBuilder() {}

    public static GitLabMergeRequestAssigneeOrganizationsFilterBuilder builder() {
        return new GitLabMergeRequestAssigneeOrganizationsFilterBuilder();
    }

    public static GitLabMergeRequestAssigneeOrganizationsFilterBuilder builder(final GitLabMergeRequestAssigneeOrganizationsFilter from) {
        return new GitLabMergeRequestAssigneeOrganizationsFilterBuilder()
                .search(from.search())
                .excludeDefault(from.excludeDefault())
                .state(from.state())
                .soloOwned(from.soloOwned());
    }

    public GitLabMergeRequestAssigneeOrganizationsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabMergeRequestAssigneeOrganizationsFilterBuilder excludeDefault(final Boolean excludeDefault) {
        this.excludeDefault = excludeDefault;
        return this;
    }

    public GitLabMergeRequestAssigneeOrganizationsFilterBuilder state(final GitLabOrganizationState state) {
        this.state = state;
        return this;
    }

    public GitLabMergeRequestAssigneeOrganizationsFilterBuilder soloOwned(final Boolean soloOwned) {
        this.soloOwned = soloOwned;
        return this;
    }

    public GitLabMergeRequestAssigneeOrganizationsFilter build() {
        return new GitLabMergeRequestAssigneeOrganizationsFilter(search, excludeDefault, state, soloOwned);
    }
}
