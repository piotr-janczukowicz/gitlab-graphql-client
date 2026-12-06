package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyzerProjectStatusTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyzerSourceEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyzerStatusEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyzerTypeForStatus;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

final class GitLabAnalyzerProjectStatusTypeSelectorImpl implements GitLabAnalyzerProjectStatusTypeSelector {

    private final Cursor cursor;

    GitLabAnalyzerProjectStatusTypeSelectorImpl(final Cursor cursor) {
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
    public @Nullable String buildId() {
        return cursor.scalar("buildId", LeafType.STRING);
    }

    @Override
    public Instant lastCall() {
        return cursor.requiredScalar("lastCall", LeafType.INSTANT);
    }

    @Override
    public int projectId() {
        return cursor.requiredScalar("projectId", LeafType.INT);
    }

    @Override
    public @Nullable GitLabAnalyzerSourceEnum source() {
        return cursor.scalar(
                "source",
                LeafType.ofEnum(GitLabAnalyzerSourceEnum::of, GitLabAnalyzerSourceEnum.SCAN_EXECUTION_POLICY));
    }

    @Override
    public GitLabAnalyzerStatusEnum status() {
        return cursor.requiredScalar(
                "status", LeafType.ofEnum(GitLabAnalyzerStatusEnum::of, GitLabAnalyzerStatusEnum.SUCCESS));
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }
}
