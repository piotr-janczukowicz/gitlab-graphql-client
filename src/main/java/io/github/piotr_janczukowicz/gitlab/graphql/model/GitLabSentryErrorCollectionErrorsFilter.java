package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitLabSentryErrorCollectionErrorsFilter(
        @Nullable String searchTerm, @Nullable String sort) {}
