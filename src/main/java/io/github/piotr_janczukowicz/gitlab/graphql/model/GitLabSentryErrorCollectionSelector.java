package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabSentryErrorCollectionSelector {

    <R extends @Nullable Object> @Nullable R detailedError(
            String id, Function<GitLabSentryDetailedErrorSelector, R> selection);

    <R extends @Nullable Object> @Nullable R errorStackTrace(
            String id, Function<GitLabSentryErrorStackTraceSelector, R> selection);

    <R extends @Nullable Object> Connection<R> errors(
            Paging paging,
            GitLabSentryErrorCollectionErrorsFilter filter,
            Function<GitLabSentryErrorSelector, R> selection);

    <R extends @Nullable Object> Connection<R> errors(Paging paging, Function<GitLabSentryErrorSelector, R> selection);

    @Nullable String externalUrl();
}
