package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabQueryAdminMemberRolesFilterBuilder {

    private Boolean assignable;
    private String id;
    private List<String> ids;
    private GitLabMemberRolesOrderBy orderBy;
    private GitLabSortDirectionEnum sort;

    private GitLabQueryAdminMemberRolesFilterBuilder() {}

    public static GitLabQueryAdminMemberRolesFilterBuilder builder() {
        return new GitLabQueryAdminMemberRolesFilterBuilder();
    }

    public static GitLabQueryAdminMemberRolesFilterBuilder builder(final GitLabQueryAdminMemberRolesFilter from) {
        return new GitLabQueryAdminMemberRolesFilterBuilder()
                .assignable(from.assignable())
                .id(from.id())
                .ids(from.ids())
                .orderBy(from.orderBy())
                .sort(from.sort());
    }

    public GitLabQueryAdminMemberRolesFilterBuilder assignable(final Boolean assignable) {
        this.assignable = assignable;
        return this;
    }

    public GitLabQueryAdminMemberRolesFilterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabQueryAdminMemberRolesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabQueryAdminMemberRolesFilterBuilder orderBy(final GitLabMemberRolesOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabQueryAdminMemberRolesFilterBuilder sort(final GitLabSortDirectionEnum sort) {
        this.sort = sort;
        return this;
    }

    public GitLabQueryAdminMemberRolesFilter build() {
        return new GitLabQueryAdminMemberRolesFilter(assignable, id, ids, orderBy, sort);
    }
}
