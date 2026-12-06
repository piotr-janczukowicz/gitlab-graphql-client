package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabProjectMlModelsFilter(
        @Nullable String name,
        @Nullable GitLabMlModelsOrderBy orderBy,
        @Nullable GitLabSortDirectionEnum sort) {}
