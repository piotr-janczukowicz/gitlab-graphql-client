package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabPolicyViolationDetailsSelector {

    <R extends @Nullable Object> List<R> anyMergeRequest(
            Function<GitLabPolicyAnyMergeRequestViolationSelector, R> selection);

    <R extends @Nullable Object> List<R> comparisonPipelines(
            Function<GitLabPolicyComparisonPipelineSelector, R> selection);

    <R extends @Nullable Object> List<R> errors(Function<GitLabPolicyErrorSelector, R> selection);

    <R extends @Nullable Object> List<R> licenseScanning(
            Function<GitLabPolicyLicenseScanningViolationSelector, R> selection);

    <R extends @Nullable Object> List<R> newScanFinding(
            Function<GitLabPolicyScanFindingViolationSelector, R> selection);

    <R extends @Nullable Object> List<R> policies(Function<GitLabPolicyViolationInfoSelector, R> selection);

    <R extends @Nullable Object> List<R> previousScanFinding(
            Function<GitLabPolicyScanFindingViolationSelector, R> selection);

    int violationsCount();
}
