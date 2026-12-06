package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectMlModelsFilterBuilder {

    private String name;
    private GitLabMlModelsOrderBy orderBy;
    private GitLabSortDirectionEnum sort;

    private GitLabProjectMlModelsFilterBuilder() {}

    public static GitLabProjectMlModelsFilterBuilder builder() {
        return new GitLabProjectMlModelsFilterBuilder();
    }

    public static GitLabProjectMlModelsFilterBuilder builder(final GitLabProjectMlModelsFilter from) {
        return new GitLabProjectMlModelsFilterBuilder()
                .name(from.name())
                .orderBy(from.orderBy())
                .sort(from.sort());
    }

    public GitLabProjectMlModelsFilterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectMlModelsFilterBuilder orderBy(final GitLabMlModelsOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabProjectMlModelsFilterBuilder sort(final GitLabSortDirectionEnum sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectMlModelsFilter build() {
        return new GitLabProjectMlModelsFilter(name, orderBy, sort);
    }
}
