package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitLabRepositoryLastCommitFilter(
        @Nullable String path,
        @Nullable String ref,
        @Nullable GitLabRefType refType) {}
