package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabQueryUsersFilterBuilder {

    private List<String> ids;
    private List<String> usernames;
    private GitLabSort sort;
    private String search;
    private Boolean admins;
    private Boolean active;
    private Boolean humans;
    private String groupId;
    private List<GitLabUserType> userTypes;

    private GitLabQueryUsersFilterBuilder() {}

    public static GitLabQueryUsersFilterBuilder builder() {
        return new GitLabQueryUsersFilterBuilder();
    }

    public static GitLabQueryUsersFilterBuilder builder(final GitLabQueryUsersFilter from) {
        return new GitLabQueryUsersFilterBuilder()
                .ids(from.ids())
                .usernames(from.usernames())
                .sort(from.sort())
                .search(from.search())
                .admins(from.admins())
                .active(from.active())
                .humans(from.humans())
                .groupId(from.groupId())
                .userTypes(from.userTypes());
    }

    public GitLabQueryUsersFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabQueryUsersFilterBuilder usernames(final List<String> usernames) {
        this.usernames = usernames;
        return this;
    }

    public GitLabQueryUsersFilterBuilder sort(final GitLabSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabQueryUsersFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabQueryUsersFilterBuilder admins(final Boolean admins) {
        this.admins = admins;
        return this;
    }

    public GitLabQueryUsersFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabQueryUsersFilterBuilder humans(final Boolean humans) {
        this.humans = humans;
        return this;
    }

    public GitLabQueryUsersFilterBuilder groupId(final String groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabQueryUsersFilterBuilder userTypes(final List<GitLabUserType> userTypes) {
        this.userTypes = userTypes;
        return this;
    }

    public GitLabQueryUsersFilter build() {
        return new GitLabQueryUsersFilter(ids, usernames, sort, search, admins, active, humans, groupId, userTypes);
    }
}
