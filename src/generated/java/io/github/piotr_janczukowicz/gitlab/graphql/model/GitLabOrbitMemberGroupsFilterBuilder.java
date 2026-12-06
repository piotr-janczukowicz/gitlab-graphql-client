package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOrbitMemberGroupsFilterBuilder {

    private Boolean enabled;
    private String search;

    private GitLabOrbitMemberGroupsFilterBuilder() {}

    public static GitLabOrbitMemberGroupsFilterBuilder builder() {
        return new GitLabOrbitMemberGroupsFilterBuilder();
    }

    public static GitLabOrbitMemberGroupsFilterBuilder builder(final GitLabOrbitMemberGroupsFilter from) {
        return new GitLabOrbitMemberGroupsFilterBuilder()
                .enabled(from.enabled())
                .search(from.search());
    }

    public GitLabOrbitMemberGroupsFilterBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitLabOrbitMemberGroupsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabOrbitMemberGroupsFilter build() {
        return new GitLabOrbitMemberGroupsFilter(enabled, search);
    }
}
