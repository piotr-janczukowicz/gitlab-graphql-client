package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitLabProjectPipelineCountsFilter(
        @Nullable String ref,
        @Nullable String sha,
        @Nullable String source) {}
