package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitLabDesignVersionDesignAtVersionFilter(
        @Nullable String designId,
        @Nullable String filename,
        @Nullable String id) {}
