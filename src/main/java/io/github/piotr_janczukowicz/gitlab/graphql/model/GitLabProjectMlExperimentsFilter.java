package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitLabProjectMlExperimentsFilter(
        @Nullable String name,
        @Nullable GitLabMlModelsOrderBy orderBy,
        @Nullable GitLabSortDirectionEnum sort) {}
