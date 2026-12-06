package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitLabRepositoryPaginatedTreeFilter(
        @Nullable String path,
        @Nullable Boolean recursive,
        @Nullable String ref,
        @Nullable GitLabRefType refType) {}
