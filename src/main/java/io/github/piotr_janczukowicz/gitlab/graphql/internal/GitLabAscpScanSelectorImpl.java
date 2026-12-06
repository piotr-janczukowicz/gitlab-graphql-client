package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAscpScanSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAscpScanType;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAscpScanSelectorImpl implements GitLabAscpScanSelector {

    private final Cursor cursor;

    GitLabAscpScanSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String baseCommitSha() {
        return cursor.scalar("baseCommitSha", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R baseScan(final Function<GitLabAscpScanSelector, R> selection) {
        return cursor.object("baseScan", child -> selection.apply(new GitLabAscpScanSelectorImpl(child)));
    }

    @Override
    public String commitSha() {
        return cursor.requiredScalar("commitSha", LeafType.STRING);
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public int scanSequence() {
        return cursor.requiredScalar("scanSequence", LeafType.INT);
    }

    @Override
    public GitLabAscpScanType scanType() {
        return cursor.requiredScalar("scanType", LeafType.ofEnum(GitLabAscpScanType::of, GitLabAscpScanType.FULL));
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }
}
