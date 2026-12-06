package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCodequalityReportsComparerReportDegradationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCodequalityReportsComparerReportSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCodequalityReportsComparerReportSummarySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCodequalityReportsComparerStatus;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCodequalityReportsComparerReportSelectorImpl
        implements GitLabCodequalityReportsComparerReportSelector {

    private final Cursor cursor;

    GitLabCodequalityReportsComparerReportSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> existingErrors(
            final Function<GitLabCodequalityReportsComparerReportDegradationSelector, R> selection) {
        return cursor.list(
                "existingErrors",
                child -> selection.apply(new GitLabCodequalityReportsComparerReportDegradationSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> newErrors(
            final Function<GitLabCodequalityReportsComparerReportDegradationSelector, R> selection) {
        return cursor.requiredList(
                "newErrors",
                child -> selection.apply(new GitLabCodequalityReportsComparerReportDegradationSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> resolvedErrors(
            final Function<GitLabCodequalityReportsComparerReportDegradationSelector, R> selection) {
        return cursor.list(
                "resolvedErrors",
                child -> selection.apply(new GitLabCodequalityReportsComparerReportDegradationSelectorImpl(child)));
    }

    @Override
    public GitLabCodequalityReportsComparerStatus status() {
        return cursor.requiredScalar(
                "status",
                LeafType.ofEnum(
                        GitLabCodequalityReportsComparerStatus::of, GitLabCodequalityReportsComparerStatus.SUCCESS));
    }

    @Override
    public <R extends @Nullable Object> R summary(
            final Function<GitLabCodequalityReportsComparerReportSummarySelector, R> selection) {
        return cursor.requiredObject(
                "summary",
                child -> selection.apply(new GitLabCodequalityReportsComparerReportSummarySelectorImpl(child)));
    }
}
