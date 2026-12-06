package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitLabRepositoryValidateCodeownerFileFilter(
        @Nullable String ref, @Nullable String path) {}
