package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabTestSuiteSelector {

    @Nullable Integer errorCount();

    @Nullable Integer failedCount();

    @Nullable String name();

    @Nullable Integer skippedCount();

    @Nullable Integer successCount();

    @Nullable String suiteError();

    <R extends @Nullable Object> Connection<R> testCases(Paging paging, Function<GitLabTestCaseSelector, R> selection);

    @Nullable Integer totalCount();

    @Nullable Double totalTime();
}
