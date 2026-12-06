package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupMemberRolesFilterBuilder {

    private Boolean assignable;
    private String id;
    private List<String> ids;
    private GitLabMemberRolesOrderBy orderBy;
    private GitLabSortDirectionEnum sort;

    private GitLabGroupMemberRolesFilterBuilder() {}

    public static GitLabGroupMemberRolesFilterBuilder builder() {
        return new GitLabGroupMemberRolesFilterBuilder();
    }

    public static GitLabGroupMemberRolesFilterBuilder builder(final GitLabGroupMemberRolesFilter from) {
        return new GitLabGroupMemberRolesFilterBuilder()
                .assignable(from.assignable())
                .id(from.id())
                .ids(from.ids())
                .orderBy(from.orderBy())
                .sort(from.sort());
    }

    public GitLabGroupMemberRolesFilterBuilder assignable(final Boolean assignable) {
        this.assignable = assignable;
        return this;
    }

    public GitLabGroupMemberRolesFilterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabGroupMemberRolesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabGroupMemberRolesFilterBuilder orderBy(final GitLabMemberRolesOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabGroupMemberRolesFilterBuilder sort(final GitLabSortDirectionEnum sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupMemberRolesFilter build() {
        return new GitLabGroupMemberRolesFilter(assignable, id, ids, orderBy, sort);
    }
}
