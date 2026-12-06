package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitLabDesignVersionsFilter(
        @Nullable String earlierOrEqualToSha, @Nullable String earlierOrEqualToId) {}
