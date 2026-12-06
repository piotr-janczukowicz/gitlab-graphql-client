package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTestReportSummarySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTestReportTotalSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTestSuiteSummarySelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabTestReportSummarySelectorImpl implements GitLabTestReportSummarySelector {

    private final Cursor cursor;

    GitLabTestReportSummarySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> testSuites(
            final Paging paging, final Function<GitLabTestSuiteSummarySelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.requiredPage(
                "testSuites",
                child -> selection.apply(new GitLabTestSuiteSummarySelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> R total(final Function<GitLabTestReportTotalSelector, R> selection) {
        return cursor.requiredObject("total", child -> selection.apply(new GitLabTestReportTotalSelectorImpl(child)));
    }
}
