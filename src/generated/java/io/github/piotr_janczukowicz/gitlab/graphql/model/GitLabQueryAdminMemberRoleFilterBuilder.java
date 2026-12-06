package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabQueryAdminMemberRoleFilterBuilder {

    private Boolean assignable;
    private String id;
    private List<String> ids;
    private GitLabMemberRolesOrderBy orderBy;
    private GitLabSortDirectionEnum sort;

    private GitLabQueryAdminMemberRoleFilterBuilder() {}

    public static GitLabQueryAdminMemberRoleFilterBuilder builder() {
        return new GitLabQueryAdminMemberRoleFilterBuilder();
    }

    public static GitLabQueryAdminMemberRoleFilterBuilder builder(final GitLabQueryAdminMemberRoleFilter from) {
        return new GitLabQueryAdminMemberRoleFilterBuilder()
                .assignable(from.assignable())
                .id(from.id())
                .ids(from.ids())
                .orderBy(from.orderBy())
                .sort(from.sort());
    }

    public GitLabQueryAdminMemberRoleFilterBuilder assignable(final Boolean assignable) {
        this.assignable = assignable;
        return this;
    }

    public GitLabQueryAdminMemberRoleFilterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabQueryAdminMemberRoleFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabQueryAdminMemberRoleFilterBuilder orderBy(final GitLabMemberRolesOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabQueryAdminMemberRoleFilterBuilder sort(final GitLabSortDirectionEnum sort) {
        this.sort = sort;
        return this;
    }

    public GitLabQueryAdminMemberRoleFilter build() {
        return new GitLabQueryAdminMemberRoleFilter(assignable, id, ids, orderBy, sort);
    }
}
