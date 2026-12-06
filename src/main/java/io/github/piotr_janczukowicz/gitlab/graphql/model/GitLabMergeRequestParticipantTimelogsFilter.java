package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import org.jspecify.annotations.Nullable;

public record GitLabMergeRequestParticipantTimelogsFilter(
        @Nullable Instant startDate,
        @Nullable Instant endDate,
        @Nullable Instant startTime,
        @Nullable Instant endTime,
        @Nullable String projectId,
        @Nullable String groupId,
        @Nullable String username,
        @Nullable GitLabTimelogSort sort) {}
