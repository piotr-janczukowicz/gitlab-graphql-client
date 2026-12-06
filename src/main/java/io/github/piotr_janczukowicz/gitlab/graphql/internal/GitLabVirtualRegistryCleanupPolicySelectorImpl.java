package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCleanupPolicyLastRunDetailedMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVirtualRegistryCleanupPolicySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.math.BigInteger;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabVirtualRegistryCleanupPolicySelectorImpl implements GitLabVirtualRegistryCleanupPolicySelector {

    private final Cursor cursor;

    GitLabVirtualRegistryCleanupPolicySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int cadence() {
        return cursor.requiredScalar("cadence", LeafType.INT);
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public boolean enabled() {
        return cursor.requiredScalar("enabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String failureMessage() {
        return cursor.scalar("failureMessage", LeafType.STRING);
    }

    @Override
    public int keepNDaysAfterDownload() {
        return cursor.requiredScalar("keepNDaysAfterDownload", LeafType.INT);
    }

    @Override
    public @Nullable Instant lastRunAt() {
        return cursor.scalar("lastRunAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Integer lastRunDeletedEntriesCount() {
        return cursor.scalar("lastRunDeletedEntriesCount", LeafType.INT);
    }

    @Override
    public @Nullable BigInteger lastRunDeletedSize() {
        return cursor.scalar("lastRunDeletedSize", LeafType.BIG_INTEGER);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R lastRunDetailedMetrics(
            final Function<GitLabCleanupPolicyLastRunDetailedMetricsSelector, R> selection) {
        return cursor.object(
                "lastRunDetailedMetrics",
                child -> selection.apply(new GitLabCleanupPolicyLastRunDetailedMetricsSelectorImpl(child)));
    }

    @Override
    public @Nullable Instant nextRunAt() {
        return cursor.scalar("nextRunAt", LeafType.INSTANT);
    }

    @Override
    public boolean notifyOnFailure() {
        return cursor.requiredScalar("notifyOnFailure", LeafType.BOOLEAN);
    }

    @Override
    public boolean notifyOnSuccess() {
        return cursor.requiredScalar("notifyOnSuccess", LeafType.BOOLEAN);
    }

    @Override
    public GitLabPolicyStatus status() {
        return cursor.requiredScalar("status", LeafType.ofEnum(GitLabPolicyStatus::of, GitLabPolicyStatus.SCHEDULED));
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }
}
