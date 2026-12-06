package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestRiskAssessmentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestRiskAssessmentStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestRiskConfidenceTier;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestRiskContributingSignalSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestRiskContributionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestRiskMissingSignalSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestRiskTier;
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
    public @Nullable Instant assessedAt() {
        return cursor.scalar("assessedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Integer confidence() {
        return cursor.scalar("confidence", LeafType.INT);
    }

    @Override
    public @Nullable GitLabMergeRequestRiskConfidenceTier confidenceTier() {
        return cursor.scalar(
                "confidenceTier",
                LeafType.ofEnum(GitLabMergeRequestRiskConfidenceTier::of, GitLabMergeRequestRiskConfidenceTier.LOW));
    }

    @Override
    public <R extends @Nullable Object> List<R> contributingSignals(
            final Function<GitLabMergeRequestRiskContributingSignalSelector, R> selection) {
        return cursor.requiredList(
                "contributingSignals",
                child -> selection.apply(new GitLabMergeRequestRiskContributingSignalSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> contributions(
            final Function<GitLabMergeRequestRiskContributionSelector, R> selection) {
        return cursor.requiredList(
                "contributions", child -> selection.apply(new GitLabMergeRequestRiskContributionSelectorImpl(child)));
    }

    @Override
    public List<String> domainTags() {
        return cursor.requiredScalarList("domainTags", LeafType.STRING);
    }

    @Override
    public @Nullable Integer duoWorkflowId() {
        return cursor.scalar("duoWorkflowId", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> List<R> missingSignals(
            final Function<GitLabMergeRequestRiskMissingSignalSelector, R> selection) {
        return cursor.requiredList(
                "missingSignals", child -> selection.apply(new GitLabMergeRequestRiskMissingSignalSelectorImpl(child)));
    }

    @Override
    public @Nullable String rationale() {
        return cursor.scalar("rationale", LeafType.STRING);
    }

    @Override
    public @Nullable Integer risk() {
        return cursor.scalar("risk", LeafType.INT);
    }

    @Override
    public @Nullable GitLabMergeRequestRiskTier riskTier() {
        return cursor.scalar(
                "riskTier", LeafType.ofEnum(GitLabMergeRequestRiskTier::of, GitLabMergeRequestRiskTier.LOW));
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
                        GitLabMergeRequestRiskAssessmentStatus::of, GitLabMergeRequestRiskAssessmentStatus.PENDING));
    }
}
