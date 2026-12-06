package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitLabTreeLastCommitFilter(
        @Nullable String path,
        @Nullable String ref,
        @Nullable GitLabRefType refType) {}
