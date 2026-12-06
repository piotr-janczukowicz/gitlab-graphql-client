package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityReportSummarySectionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityReportSummarySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSecurityReportSummarySelectorImpl implements GitLabSecurityReportSummarySelector {

    private final Cursor cursor;

    GitLabSecurityReportSummarySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R apiFuzzing(
            final Function<GitLabSecurityReportSummarySectionSelector, R> selection) {
        return cursor.object(
                "apiFuzzing", child -> selection.apply(new GitLabSecurityReportSummarySectionSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R clusterImageScanning(
            final Function<GitLabSecurityReportSummarySectionSelector, R> selection) {
        return cursor.object(
                "clusterImageScanning",
                child -> selection.apply(new GitLabSecurityReportSummarySectionSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R containerScanning(
            final Function<GitLabSecurityReportSummarySectionSelector, R> selection) {
        return cursor.object(
                "containerScanning",
                child -> selection.apply(new GitLabSecurityReportSummarySectionSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R containerScanningForRegistry(
            final Function<GitLabSecurityReportSummarySectionSelector, R> selection) {
        return cursor.object(
                "containerScanningForRegistry",
                child -> selection.apply(new GitLabSecurityReportSummarySectionSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R coverageFuzzing(
            final Function<GitLabSecurityReportSummarySectionSelector, R> selection) {
        return cursor.object(
                "coverageFuzzing", child -> selection.apply(new GitLabSecurityReportSummarySectionSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R dast(
            final Function<GitLabSecurityReportSummarySectionSelector, R> selection) {
        return cursor.object(
                "dast", child -> selection.apply(new GitLabSecurityReportSummarySectionSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R dependencyScanning(
            final Function<GitLabSecurityReportSummarySectionSelector, R> selection) {
        return cursor.object(
                "dependencyScanning",
                child -> selection.apply(new GitLabSecurityReportSummarySectionSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R generic(
            final Function<GitLabSecurityReportSummarySectionSelector, R> selection) {
        return cursor.object(
                "generic", child -> selection.apply(new GitLabSecurityReportSummarySectionSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R sarif(
            final Function<GitLabSecurityReportSummarySectionSelector, R> selection) {
        return cursor.object(
                "sarif", child -> selection.apply(new GitLabSecurityReportSummarySectionSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R sast(
            final Function<GitLabSecurityReportSummarySectionSelector, R> selection) {
        return cursor.object(
                "sast", child -> selection.apply(new GitLabSecurityReportSummarySectionSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R secretDetection(
            final Function<GitLabSecurityReportSummarySectionSelector, R> selection) {
        return cursor.object(
                "secretDetection", child -> selection.apply(new GitLabSecurityReportSummarySectionSelectorImpl(child)));
    }
}
