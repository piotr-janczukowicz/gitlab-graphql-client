package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestRiskAreaResultSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestRiskAssessmentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestRiskAssessmentStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestRiskCriteriaFileSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestRiskLevel;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabMergeRequestRiskAssessmentSelectorImpl implements GitLabMergeRequestRiskAssessmentSelector {

    private final Cursor cursor;

    GitLabMergeRequestRiskAssessmentSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> areaResults(
            final Function<GitLabMergeRequestRiskAreaResultSelector, R> selection) {
        return cursor.requiredList(
                "areaResults", child -> selection.apply(new GitLabMergeRequestRiskAreaResultSelectorImpl(child)));
    }

    @Override
    public @Nullable Integer assessedFilesCount() {
        return cursor.scalar("assessedFilesCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer changedFilesCount() {
        return cursor.scalar("changedFilesCount", LeafType.INT);
    }

    @Override
    public @Nullable Instant completedAt() {
        return cursor.scalar("completedAt", LeafType.INSTANT);
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> List<R> criteriaFiles(
            final Function<GitLabMergeRequestRiskCriteriaFileSelector, R> selection) {
        return cursor.requiredList(
                "criteriaFiles", child -> selection.apply(new GitLabMergeRequestRiskCriteriaFileSelectorImpl(child)));
    }

    @Override
    public @Nullable Integer duoWorkflowId() {
        return cursor.scalar("duoWorkflowId", LeafType.INT);
    }

    @Override
    public String headSha() {
        return cursor.requiredScalar("headSha", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabMergeRequestRiskLevel riskLevel() {
        return cursor.scalar(
                "riskLevel", LeafType.ofEnum(GitLabMergeRequestRiskLevel::of, GitLabMergeRequestRiskLevel.LOW));
    }

    @Override
    public boolean stale() {
        return cursor.requiredScalar("stale", LeafType.BOOLEAN);
    }

    @Override
    public GitLabMergeRequestRiskAssessmentStatus status() {
        return cursor.requiredScalar(
                "status",
                LeafType.ofEnum(
                        GitLabMergeRequestRiskAssessmentStatus::of, GitLabMergeRequestRiskAssessmentStatus.RUNNING));
    }
}
