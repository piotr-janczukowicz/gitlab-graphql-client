package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabNamespaceImportSourceUsersFilterBuilder {

    private List<GitLabImportSourceUserStatus> statuses;
    private String search;
    private GitLabSourceUserSort sort;

    private GitLabNamespaceImportSourceUsersFilterBuilder() {}

    public static GitLabNamespaceImportSourceUsersFilterBuilder builder() {
        return new GitLabNamespaceImportSourceUsersFilterBuilder();
    }

    public static GitLabNamespaceImportSourceUsersFilterBuilder builder(final GitLabNamespaceImportSourceUsersFilter from) {
        return new GitLabNamespaceImportSourceUsersFilterBuilder()
                .statuses(from.statuses())
                .search(from.search())
                .sort(from.sort());
    }

    public GitLabNamespaceImportSourceUsersFilterBuilder statuses(final List<GitLabImportSourceUserStatus> statuses) {
        this.statuses = statuses;
        return this;
    }

    public GitLabNamespaceImportSourceUsersFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabNamespaceImportSourceUsersFilterBuilder sort(final GitLabSourceUserSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabNamespaceImportSourceUsersFilter build() {
        return new GitLabNamespaceImportSourceUsersFilter(statuses, search, sort);
    }
}
