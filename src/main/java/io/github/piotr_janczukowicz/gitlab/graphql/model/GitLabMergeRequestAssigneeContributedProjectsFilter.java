package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitLabMergeRequestAssigneeContributedProjectsFilter(
        @Nullable String search,
        @Nullable GitLabProjectSort sort,
        @Nullable GitLabAccessLevelEnum minAccessLevel,
        @Nullable Boolean includePersonal,
        @Nullable String programmingLanguageName,
        @Nullable Boolean active) {}
