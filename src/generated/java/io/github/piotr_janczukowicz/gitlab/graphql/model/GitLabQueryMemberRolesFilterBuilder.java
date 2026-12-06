package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabQueryMemberRolesFilterBuilder {

    private Boolean assignable;
    private String id;
    private List<String> ids;
    private GitLabMemberRolesOrderBy orderBy;
    private GitLabSortDirectionEnum sort;

    private GitLabQueryMemberRolesFilterBuilder() {}

    public static GitLabQueryMemberRolesFilterBuilder builder() {
        return new GitLabQueryMemberRolesFilterBuilder();
    }

    public static GitLabQueryMemberRolesFilterBuilder builder(final GitLabQueryMemberRolesFilter from) {
        return new GitLabQueryMemberRolesFilterBuilder()
                .assignable(from.assignable())
                .id(from.id())
                .ids(from.ids())
                .orderBy(from.orderBy())
                .sort(from.sort());
    }

    public GitLabQueryMemberRolesFilterBuilder assignable(final Boolean assignable) {
        this.assignable = assignable;
        return this;
    }

    public GitLabQueryMemberRolesFilterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabQueryMemberRolesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabQueryMemberRolesFilterBuilder orderBy(final GitLabMemberRolesOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabQueryMemberRolesFilterBuilder sort(final GitLabSortDirectionEnum sort) {
        this.sort = sort;
        return this;
    }

    public GitLabQueryMemberRolesFilter build() {
        return new GitLabQueryMemberRolesFilter(assignable, id, ids, orderBy, sort);
    }
}
