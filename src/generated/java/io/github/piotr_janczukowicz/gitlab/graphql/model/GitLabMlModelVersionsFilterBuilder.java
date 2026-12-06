package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMlModelVersionsFilterBuilder {

    private String version;
    private GitLabMlModelVersionsOrderBy orderBy;
    private GitLabSortDirectionEnum sort;

    private GitLabMlModelVersionsFilterBuilder() {}

    public static GitLabMlModelVersionsFilterBuilder builder() {
        return new GitLabMlModelVersionsFilterBuilder();
    }

    public static GitLabMlModelVersionsFilterBuilder builder(final GitLabMlModelVersionsFilter from) {
        return new GitLabMlModelVersionsFilterBuilder()
                .version(from.version())
                .orderBy(from.orderBy())
                .sort(from.sort());
    }

    public GitLabMlModelVersionsFilterBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitLabMlModelVersionsFilterBuilder orderBy(final GitLabMlModelVersionsOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabMlModelVersionsFilterBuilder sort(final GitLabSortDirectionEnum sort) {
        this.sort = sort;
        return this;
    }

    public GitLabMlModelVersionsFilter build() {
        return new GitLabMlModelVersionsFilter(version, orderBy, sort);
    }
}
