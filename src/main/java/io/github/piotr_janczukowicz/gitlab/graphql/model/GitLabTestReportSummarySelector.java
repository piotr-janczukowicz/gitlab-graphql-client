package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabTestReportSummarySelector {

    <R extends @Nullable Object> Connection<R> testSuites(
            Paging paging, Function<GitLabTestSuiteSummarySelector, R> selection);

    <R extends @Nullable Object> R total(Function<GitLabTestReportTotalSelector, R> selection);
}
