package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupDescendantGroupsFilterBuilder {

    private Boolean includeParentDescendants;
    private Boolean owned;
    private String search;
    private List<String> ids;
    private Boolean archived;
    private GitLabGroupSort sort;

    private GitLabGroupDescendantGroupsFilterBuilder() {}

    public static GitLabGroupDescendantGroupsFilterBuilder builder() {
        return new GitLabGroupDescendantGroupsFilterBuilder();
    }

    public static GitLabGroupDescendantGroupsFilterBuilder builder(final GitLabGroupDescendantGroupsFilter from) {
        return new GitLabGroupDescendantGroupsFilterBuilder()
                .includeParentDescendants(from.includeParentDescendants())
                .owned(from.owned())
                .search(from.search())
                .ids(from.ids())
                .archived(from.archived())
                .sort(from.sort());
    }

    public GitLabGroupDescendantGroupsFilterBuilder includeParentDescendants(final Boolean includeParentDescendants) {
        this.includeParentDescendants = includeParentDescendants;
        return this;
    }

    public GitLabGroupDescendantGroupsFilterBuilder owned(final Boolean owned) {
        this.owned = owned;
        return this;
    }

    public GitLabGroupDescendantGroupsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupDescendantGroupsFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabGroupDescendantGroupsFilterBuilder archived(final Boolean archived) {
        this.archived = archived;
        return this;
    }

    public GitLabGroupDescendantGroupsFilterBuilder sort(final GitLabGroupSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupDescendantGroupsFilter build() {
        return new GitLabGroupDescendantGroupsFilter(includeParentDescendants, owned, search, ids, archived, sort);
    }
}
