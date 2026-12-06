package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabMergeRequestParticipantPersonalAccessTokensFilter(
        @Nullable String id,
        @Nullable String search,
        @Nullable GitLabAccessTokenSort sort,
        @Nullable GitLabAccessTokenState state,
        @Nullable Boolean revoked,
        @Nullable LocalDate expiresBefore,
        @Nullable LocalDate expiresAfter,
        @Nullable Instant createdBefore,
        @Nullable Instant createdAfter,
        @Nullable Instant lastUsedBefore,
        @Nullable Instant lastUsedAfter) {}
