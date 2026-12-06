package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabQueryMemberRoleFilterBuilder {

    private Boolean assignable;
    private String id;
    private List<String> ids;
    private GitLabMemberRolesOrderBy orderBy;
    private GitLabSortDirectionEnum sort;

    private GitLabQueryMemberRoleFilterBuilder() {}

    public static GitLabQueryMemberRoleFilterBuilder builder() {
        return new GitLabQueryMemberRoleFilterBuilder();
    }

    public static GitLabQueryMemberRoleFilterBuilder builder(final GitLabQueryMemberRoleFilter from) {
        return new GitLabQueryMemberRoleFilterBuilder()
                .assignable(from.assignable())
                .id(from.id())
                .ids(from.ids())
                .orderBy(from.orderBy())
                .sort(from.sort());
    }

    public GitLabQueryMemberRoleFilterBuilder assignable(final Boolean assignable) {
        this.assignable = assignable;
        return this;
    }

    public GitLabQueryMemberRoleFilterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabQueryMemberRoleFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabQueryMemberRoleFilterBuilder orderBy(final GitLabMemberRolesOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabQueryMemberRoleFilterBuilder sort(final GitLabSortDirectionEnum sort) {
        this.sort = sort;
        return this;
    }

    public GitLabQueryMemberRoleFilter build() {
        return new GitLabQueryMemberRoleFilter(assignable, id, ids, orderBy, sort);
    }
}
