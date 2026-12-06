package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSentryErrorStackTraceContextSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSentryErrorStackTraceEntrySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSentryErrorStackTraceEntrySelectorImpl implements GitLabSentryErrorStackTraceEntrySelector {

    private final Cursor cursor;

    GitLabSentryErrorStackTraceEntrySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String col() {
        return cursor.scalar("col", LeafType.STRING);
    }

    @Override
    public @Nullable String fileName() {
        return cursor.scalar("fileName", LeafType.STRING);
    }

    @Override
    public @Nullable String function() {
        return cursor.scalar("function", LeafType.STRING);
    }

    @Override
    public @Nullable String line() {
        return cursor.scalar("line", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> traceContext(
            final Function<GitLabSentryErrorStackTraceContextSelector, R> selection) {
        return cursor.list(
                "traceContext", child -> selection.apply(new GitLabSentryErrorStackTraceContextSelectorImpl(child)));
    }
}
