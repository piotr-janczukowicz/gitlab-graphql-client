package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupImportSourceUsersFilterBuilder {

    private List<GitLabImportSourceUserStatus> statuses;
    private String search;
    private GitLabSourceUserSort sort;

    private GitLabGroupImportSourceUsersFilterBuilder() {}

    public static GitLabGroupImportSourceUsersFilterBuilder builder() {
        return new GitLabGroupImportSourceUsersFilterBuilder();
    }

    public static GitLabGroupImportSourceUsersFilterBuilder builder(final GitLabGroupImportSourceUsersFilter from) {
        return new GitLabGroupImportSourceUsersFilterBuilder()
                .statuses(from.statuses())
                .search(from.search())
                .sort(from.sort());
    }

    public GitLabGroupImportSourceUsersFilterBuilder statuses(final List<GitLabImportSourceUserStatus> statuses) {
        this.statuses = statuses;
        return this;
    }

    public GitLabGroupImportSourceUsersFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupImportSourceUsersFilterBuilder sort(final GitLabSourceUserSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupImportSourceUsersFilter build() {
        return new GitLabGroupImportSourceUsersFilter(statuses, search, sort);
    }
}
