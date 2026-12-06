package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitLabProjectIterationCadencesFilter(
        @Nullable String id,
        @Nullable String title,
        @Nullable Integer durationInWeeks,
        @Nullable Boolean automatic,
        @Nullable Boolean active,
        @Nullable Boolean includeAncestorGroups) {}
