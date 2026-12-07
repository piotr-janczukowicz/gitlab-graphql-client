package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabMergeRequestRiskAssessmentSelector {

    <R extends @Nullable Object> List<R> areaResults(Function<GitLabMergeRequestRiskAreaResultSelector, R> selection);

    @Nullable Integer assessedFilesCount();

    @Nullable Integer changedFilesCount();

    @Nullable Instant completedAt();

    Instant createdAt();

    <R extends @Nullable Object> List<R> criteriaFiles(
            Function<GitLabMergeRequestRiskCriteriaFileSelector, R> selection);

    @Nullable Integer duoWorkflowId();

    String headSha();

    String id();

    @Nullable GitLabMergeRequestRiskLevel riskLevel();

    boolean stale();

    GitLabMergeRequestRiskAssessmentStatus status();
}
