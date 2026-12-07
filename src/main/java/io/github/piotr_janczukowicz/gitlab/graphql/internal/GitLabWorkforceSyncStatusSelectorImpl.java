package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkforceLastSyncStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkforceSyncStatusSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

final class GitLabWorkforceSyncStatusSelectorImpl implements GitLabWorkforceSyncStatusSelector {

    private final Cursor cursor;

    GitLabWorkforceSyncStatusSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Instant lastSuccessfulSyncAt() {
        return cursor.scalar("lastSuccessfulSyncAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Integer matchedCount() {
        return cursor.scalar("matchedCount", LeafType.INT);
    }

    @Override
    public GitLabWorkforceLastSyncStatus status() {
        return cursor.requiredScalar(
                "status", LeafType.ofEnum(GitLabWorkforceLastSyncStatus::of, GitLabWorkforceLastSyncStatus.NEVER_RUN));
    }

    @Override
    public @Nullable Integer unmatchedCount() {
        return cursor.scalar("unmatchedCount", LeafType.INT);
    }
}
