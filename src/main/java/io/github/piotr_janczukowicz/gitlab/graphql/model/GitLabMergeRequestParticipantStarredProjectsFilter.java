package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitLabMergeRequestParticipantStarredProjectsFilter(
        @Nullable String search,
        @Nullable Boolean active,
        @Nullable GitLabProjectSort sort,
        @Nullable GitLabAccessLevelEnum minAccessLevel,
        @Nullable String programmingLanguageName) {}
