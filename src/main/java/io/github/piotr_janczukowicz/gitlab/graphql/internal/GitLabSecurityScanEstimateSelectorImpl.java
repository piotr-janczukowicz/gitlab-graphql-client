package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanEstimateSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanEstimateState;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabSecurityScanEstimateSelectorImpl implements GitLabSecurityScanEstimateSelector {

    private final Cursor cursor;

    GitLabSecurityScanEstimateSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String effort() {
        return cursor.scalar("effort", LeafType.STRING);
    }

    @Override
    public String label() {
        return cursor.requiredScalar("label", LeafType.STRING);
    }

    @Override
    public @Nullable Integer max() {
        return cursor.scalar("max", LeafType.INT);
    }

    @Override
    public @Nullable Integer min() {
        return cursor.scalar("min", LeafType.INT);
    }

    @Override
    public @Nullable String model() {
        return cursor.scalar("model", LeafType.STRING);
    }

    @Override
    public GitLabSecurityScanEstimateState state() {
        return cursor.requiredScalar(
                "state", LeafType.ofEnum(GitLabSecurityScanEstimateState::of, GitLabSecurityScanEstimateState.RANGE));
    }

    @Override
    public @Nullable Integer typical() {
        return cursor.scalar("typical", LeafType.INT);
    }
}
