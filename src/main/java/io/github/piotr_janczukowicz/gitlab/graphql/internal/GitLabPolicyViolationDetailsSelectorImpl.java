package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyAnyMergeRequestViolationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyComparisonPipelineSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyErrorSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyLicenseScanningViolationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyScanFindingViolationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyViolationDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyViolationInfoSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabPolicyViolationDetailsSelectorImpl implements GitLabPolicyViolationDetailsSelector {

    private final Cursor cursor;

    GitLabPolicyViolationDetailsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> anyMergeRequest(
            final Function<GitLabPolicyAnyMergeRequestViolationSelector, R> selection) {
        return cursor.requiredList(
                "anyMergeRequest",
                child -> selection.apply(new GitLabPolicyAnyMergeRequestViolationSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> comparisonPipelines(
            final Function<GitLabPolicyComparisonPipelineSelector, R> selection) {
        return cursor.requiredList(
                "comparisonPipelines", child -> selection.apply(new GitLabPolicyComparisonPipelineSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> errors(final Function<GitLabPolicyErrorSelector, R> selection) {
        return cursor.requiredList("errors", child -> selection.apply(new GitLabPolicyErrorSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> licenseScanning(
            final Function<GitLabPolicyLicenseScanningViolationSelector, R> selection) {
        return cursor.requiredList(
                "licenseScanning",
                child -> selection.apply(new GitLabPolicyLicenseScanningViolationSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> newScanFinding(
            final Function<GitLabPolicyScanFindingViolationSelector, R> selection) {
        return cursor.requiredList(
                "newScanFinding", child -> selection.apply(new GitLabPolicyScanFindingViolationSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> policies(
            final Function<GitLabPolicyViolationInfoSelector, R> selection) {
        return cursor.requiredList(
                "policies", child -> selection.apply(new GitLabPolicyViolationInfoSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> previousScanFinding(
            final Function<GitLabPolicyScanFindingViolationSelector, R> selection) {
        return cursor.requiredList(
                "previousScanFinding",
                child -> selection.apply(new GitLabPolicyScanFindingViolationSelectorImpl(child)));
    }

    @Override
    public int violationsCount() {
        return cursor.requiredScalar("violationsCount", LeafType.INT);
    }
}
