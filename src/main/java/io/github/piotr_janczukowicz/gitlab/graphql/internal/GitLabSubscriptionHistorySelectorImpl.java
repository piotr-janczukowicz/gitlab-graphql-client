package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionHistoryChangeType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionHistorySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

final class GitLabSubscriptionHistorySelectorImpl implements GitLabSubscriptionHistorySelector {

    private final Cursor cursor;

    GitLabSubscriptionHistorySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable GitLabSubscriptionHistoryChangeType changeType() {
        return cursor.scalar(
                "changeType",
                LeafType.ofEnum(
                        GitLabSubscriptionHistoryChangeType::of,
                        GitLabSubscriptionHistoryChangeType.GITLAB_SUBSCRIPTION_UPDATED));
    }

    @Override
    public @Nullable Instant createdAt() {
        return cursor.scalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Instant endDate() {
        return cursor.scalar("endDate", LeafType.INSTANT);
    }

    @Override
    public @Nullable Integer maxSeatsUsed() {
        return cursor.scalar("maxSeatsUsed", LeafType.INT);
    }

    @Override
    public @Nullable Integer seats() {
        return cursor.scalar("seats", LeafType.INT);
    }

    @Override
    public @Nullable Integer seatsInUse() {
        return cursor.scalar("seatsInUse", LeafType.INT);
    }

    @Override
    public @Nullable Instant startDate() {
        return cursor.scalar("startDate", LeafType.INSTANT);
    }
}
