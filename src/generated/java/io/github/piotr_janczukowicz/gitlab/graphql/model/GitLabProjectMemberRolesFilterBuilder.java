package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectMemberRolesFilterBuilder {

    private Boolean assignable;
    private String id;
    private List<String> ids;
    private GitLabMemberRolesOrderBy orderBy;
    private GitLabSortDirectionEnum sort;

    private GitLabProjectMemberRolesFilterBuilder() {}

    public static GitLabProjectMemberRolesFilterBuilder builder() {
        return new GitLabProjectMemberRolesFilterBuilder();
    }

    public static GitLabProjectMemberRolesFilterBuilder builder(final GitLabProjectMemberRolesFilter from) {
        return new GitLabProjectMemberRolesFilterBuilder()
                .assignable(from.assignable())
                .id(from.id())
                .ids(from.ids())
                .orderBy(from.orderBy())
                .sort(from.sort());
    }

    public GitLabProjectMemberRolesFilterBuilder assignable(final Boolean assignable) {
        this.assignable = assignable;
        return this;
    }

    public GitLabProjectMemberRolesFilterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabProjectMemberRolesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabProjectMemberRolesFilterBuilder orderBy(final GitLabMemberRolesOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabProjectMemberRolesFilterBuilder sort(final GitLabSortDirectionEnum sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectMemberRolesFilter build() {
        return new GitLabProjectMemberRolesFilter(assignable, id, ids, orderBy, sort);
    }
}
