package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import org.jspecify.annotations.Nullable;

public record GitLabDevopsAdoptionEnabledNamespaceSnapshotsFilter(
        @Nullable Instant endTimeBefore, @Nullable Instant endTimeAfter) {}
