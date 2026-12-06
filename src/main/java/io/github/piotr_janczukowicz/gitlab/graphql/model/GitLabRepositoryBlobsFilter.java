package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitLabRepositoryBlobsFilter(
        @Nullable String ref, @Nullable GitLabRefType refType) {}
