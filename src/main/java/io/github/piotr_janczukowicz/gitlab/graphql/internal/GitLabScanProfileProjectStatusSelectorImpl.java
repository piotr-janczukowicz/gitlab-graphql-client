package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanProfileProjectStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanProfileStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanProfileTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabScanProfileProjectStatusSelectorImpl implements GitLabScanProfileProjectStatusSelector {

    private final Cursor cursor;

    GitLabScanProfileProjectStatusSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String buildId() {
        return cursor.scalar("buildId", LeafType.STRING);
    }

    @Override
    public int consecutiveFailureCount() {
        return cursor.requiredScalar("consecutiveFailureCount", LeafType.INT);
    }

    @Override
    public int consecutiveSuccessCount() {
        return cursor.requiredScalar("consecutiveSuccessCount", LeafType.INT);
    }

    @Override
    public @Nullable Instant lastScanAt() {
        return cursor.scalar("lastScanAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> R scanProfile(final Function<GitLabScanProfileTypeSelector, R> selection) {
        return cursor.requiredObject(
                "scanProfile", child -> selection.apply(new GitLabScanProfileTypeSelectorImpl(child)));
    }

    @Override
    public GitLabScanProfileStatus status() {
        return cursor.requiredScalar(
                "status", LeafType.ofEnum(GitLabScanProfileStatus::of, GitLabScanProfileStatus.NOT_CONFIGURED));
    }
}
