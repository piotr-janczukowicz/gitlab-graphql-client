package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabRepositoryCommitsFilter(
        @Nullable String path,
        @Nullable String query,
        @Nullable String author,
        @Nullable Instant committedBefore,
        @Nullable Instant committedAfter,
        @Nullable Boolean firstParent,
        @Nullable GitLabCommitOrder order) {}
