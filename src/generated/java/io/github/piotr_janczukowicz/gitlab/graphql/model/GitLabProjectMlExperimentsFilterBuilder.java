package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectMlExperimentsFilterBuilder {

    private String name;
    private GitLabMlModelsOrderBy orderBy;
    private GitLabSortDirectionEnum sort;

    private GitLabProjectMlExperimentsFilterBuilder() {}

    public static GitLabProjectMlExperimentsFilterBuilder builder() {
        return new GitLabProjectMlExperimentsFilterBuilder();
    }

    public static GitLabProjectMlExperimentsFilterBuilder builder(final GitLabProjectMlExperimentsFilter from) {
        return new GitLabProjectMlExperimentsFilterBuilder()
                .name(from.name())
                .orderBy(from.orderBy())
                .sort(from.sort());
    }

    public GitLabProjectMlExperimentsFilterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectMlExperimentsFilterBuilder orderBy(final GitLabMlModelsOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabProjectMlExperimentsFilterBuilder sort(final GitLabSortDirectionEnum sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectMlExperimentsFilter build() {
        return new GitLabProjectMlExperimentsFilter(name, orderBy, sort);
    }
}
