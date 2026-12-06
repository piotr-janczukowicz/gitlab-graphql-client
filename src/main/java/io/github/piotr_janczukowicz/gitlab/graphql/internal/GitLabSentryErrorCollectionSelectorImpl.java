package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSentryDetailedErrorSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSentryErrorCollectionErrorsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSentryErrorCollectionErrorsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSentryErrorCollectionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSentryErrorSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSentryErrorStackTraceSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSentryErrorCollectionSelectorImpl implements GitLabSentryErrorCollectionSelector {

    private static final String TYPE_STRING = "String";
    private static final String PARAM_ID = "id";

    private final Cursor cursor;

    GitLabSentryErrorCollectionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R detailedError(
            final String id, final Function<GitLabSentryDetailedErrorSelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        return cursor.object(
                "detailedError",
                child -> selection.apply(new GitLabSentryDetailedErrorSelectorImpl(child)),
                Argument.of(PARAM_ID, "GitlabErrorTrackingDetailedErrorID!", id));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R errorStackTrace(
            final String id, final Function<GitLabSentryErrorStackTraceSelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        return cursor.object(
                "errorStackTrace",
                child -> selection.apply(new GitLabSentryErrorStackTraceSelectorImpl(child)),
                Argument.of(PARAM_ID, "GitlabErrorTrackingDetailedErrorID!", id));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> errors(
            final Paging paging,
            final GitLabSentryErrorCollectionErrorsFilter filter,
            final Function<GitLabSentryErrorSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "errors",
                child -> selection.apply(new GitLabSentryErrorSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", TYPE_STRING, paging.cursor()),
                Argument.of("searchTerm", TYPE_STRING, filter.searchTerm()),
                Argument.of("sort", TYPE_STRING, filter.sort()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> errors(
            final Paging paging, final Function<GitLabSentryErrorSelector, R> selection) {
        return errors(
                paging, GitLabSentryErrorCollectionErrorsFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable String externalUrl() {
        return cursor.scalar("externalUrl", LeafType.STRING);
    }
}
