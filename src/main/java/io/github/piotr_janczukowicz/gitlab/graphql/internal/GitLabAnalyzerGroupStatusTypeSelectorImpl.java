package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyzerGroupStatusTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyzerTypeForStatus;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;

final class GitLabAnalyzerGroupStatusTypeSelectorImpl implements GitLabAnalyzerGroupStatusTypeSelector {

    private final Cursor cursor;

    GitLabAnalyzerGroupStatusTypeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public GitLabAnalyzerTypeForStatus analyzerType() {
        return cursor.requiredScalar(
                "analyzerType",
                LeafType.ofEnum(
                        GitLabAnalyzerTypeForStatus::of,
                        GitLabAnalyzerTypeForStatus.DEPENDENCY_SCANNING_POST_PROCESSING));
    }

    @Override
    public int failure() {
        return cursor.requiredScalar("failure", LeafType.INT);
    }

    @Override
    public int namespaceId() {
        return cursor.requiredScalar("namespaceId", LeafType.INT);
    }

    @Override
    public int notConfigured() {
        return cursor.requiredScalar("notConfigured", LeafType.INT);
    }

    @Override
    public int stale() {
        return cursor.requiredScalar("stale", LeafType.INT);
    }

    @Override
    public int success() {
        return cursor.requiredScalar("success", LeafType.INT);
    }

    @Override
    public int totalProjectsCount() {
        return cursor.requiredScalar("totalProjectsCount", LeafType.INT);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }
}
