package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretRotationInfoSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretRotationStatus;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

final class GitLabSecretRotationInfoSelectorImpl implements GitLabSecretRotationInfoSelector {

    private final Cursor cursor;

    GitLabSecretRotationInfoSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Instant lastReminderAt() {
        return cursor.scalar("lastReminderAt", LeafType.INSTANT);
    }

    @Override
    public Instant nextReminderAt() {
        return cursor.requiredScalar("nextReminderAt", LeafType.INSTANT);
    }

    @Override
    public int rotationIntervalDays() {
        return cursor.requiredScalar("rotationIntervalDays", LeafType.INT);
    }

    @Override
    public GitLabSecretRotationStatus status() {
        return cursor.requiredScalar(
                "status", LeafType.ofEnum(GitLabSecretRotationStatus::of, GitLabSecretRotationStatus.OK));
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }
}
