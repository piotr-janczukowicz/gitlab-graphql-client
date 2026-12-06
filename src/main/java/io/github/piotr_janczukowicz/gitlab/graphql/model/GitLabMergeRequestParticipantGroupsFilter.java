package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitLabMergeRequestParticipantGroupsFilter(
        @Nullable GitLabGroupPermission permissionScope,
        @Nullable String search,
        @Nullable Boolean soloOwned,
        @Nullable GitLabGroupSort sort) {}
