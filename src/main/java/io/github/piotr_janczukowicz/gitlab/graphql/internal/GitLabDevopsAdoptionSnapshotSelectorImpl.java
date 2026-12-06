package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDevopsAdoptionSnapshotSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

final class GitLabDevopsAdoptionSnapshotSelectorImpl implements GitLabDevopsAdoptionSnapshotSelector {

    private final Cursor cursor;

    GitLabDevopsAdoptionSnapshotSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer codeOwnersUsedCount() {
        return cursor.scalar("codeOwnersUsedCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer coverageFuzzingEnabledCount() {
        return cursor.scalar("coverageFuzzingEnabledCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer dastEnabledCount() {
        return cursor.scalar("dastEnabledCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer dependencyScanningEnabledCount() {
        return cursor.scalar("dependencyScanningEnabledCount", LeafType.INT);
    }

    @Override
    public boolean deploySucceeded() {
        return cursor.requiredScalar("deploySucceeded", LeafType.BOOLEAN);
    }

    @Override
    public Instant endTime() {
        return cursor.requiredScalar("endTime", LeafType.INSTANT);
    }

    @Override
    public boolean issueOpened() {
        return cursor.requiredScalar("issueOpened", LeafType.BOOLEAN);
    }

    @Override
    public boolean mergeRequestApproved() {
        return cursor.requiredScalar("mergeRequestApproved", LeafType.BOOLEAN);
    }

    @Override
    public boolean mergeRequestOpened() {
        return cursor.requiredScalar("mergeRequestOpened", LeafType.BOOLEAN);
    }

    @Override
    public boolean pipelineSucceeded() {
        return cursor.requiredScalar("pipelineSucceeded", LeafType.BOOLEAN);
    }

    @Override
    public Instant recordedAt() {
        return cursor.requiredScalar("recordedAt", LeafType.INSTANT);
    }

    @Override
    public boolean runnerConfigured() {
        return cursor.requiredScalar("runnerConfigured", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Integer sastEnabledCount() {
        return cursor.scalar("sastEnabledCount", LeafType.INT);
    }

    @Override
    public Instant startTime() {
        return cursor.requiredScalar("startTime", LeafType.INSTANT);
    }

    @Override
    public @Nullable Integer totalProjectsCount() {
        return cursor.scalar("totalProjectsCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer vulnerabilityManagementUsedCount() {
        return cursor.scalar("vulnerabilityManagementUsedCount", LeafType.INT);
    }
}
