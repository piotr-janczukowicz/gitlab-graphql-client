package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabMergeRequestRiskAssessmentSelector {

    @Nullable Instant assessedAt();

    @Nullable Integer confidence();

    @Nullable GitLabMergeRequestRiskConfidenceTier confidenceTier();

    <R extends @Nullable Object> List<R> contributingSignals(
            Function<GitLabMergeRequestRiskContributingSignalSelector, R> selection);

    <R extends @Nullable Object> List<R> contributions(
            Function<GitLabMergeRequestRiskContributionSelector, R> selection);

    List<String> domainTags();

    @Nullable Integer duoWorkflowId();

    <R extends @Nullable Object> List<R> missingSignals(
            Function<GitLabMergeRequestRiskMissingSignalSelector, R> selection);

    @Nullable String rationale();

    @Nullable Integer risk();

    @Nullable GitLabMergeRequestRiskTier riskTier();

    boolean stale();

    GitLabMergeRequestRiskAssessmentStatus status();
}
