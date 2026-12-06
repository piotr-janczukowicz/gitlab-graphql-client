package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitLabGroupEnvironmentScopesFilter(
        @Nullable String name, @Nullable String search) {}
