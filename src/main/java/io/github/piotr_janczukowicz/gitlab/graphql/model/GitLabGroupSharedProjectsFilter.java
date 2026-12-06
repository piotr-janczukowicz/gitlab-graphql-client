package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitLabGroupSharedProjectsFilter(
        @Nullable String search,
        @Nullable String sort,
        @Nullable GitLabAccessLevelEnum minAccessLevel,
        @Nullable String programmingLanguageName,
        @Nullable Boolean active) {}
