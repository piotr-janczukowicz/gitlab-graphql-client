package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabErrorTrackingStackTraceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetErrorTrackingStackTraceContextSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabErrorTrackingStackTraceSelectorImpl implements GitLabErrorTrackingStackTraceSelector {

    private final Cursor cursor;

    GitLabErrorTrackingStackTraceSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String absolutePath() {
        return cursor.scalar("absolutePath", LeafType.STRING);
    }

    @Override
    public @Nullable Integer columnNumber() {
        return cursor.scalar("columnNumber", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> List<R> context(
            final Function<GitLabWorkItemWidgetErrorTrackingStackTraceContextSelector, R> selection) {
        return cursor.list(
                "context",
                child -> selection.apply(new GitLabWorkItemWidgetErrorTrackingStackTraceContextSelectorImpl(child)));
    }

    @Override
    public @Nullable String filename() {
        return cursor.scalar("filename", LeafType.STRING);
    }

    @Override
    public @Nullable String function() {
        return cursor.scalar("function", LeafType.STRING);
    }

    @Override
    public @Nullable Integer lineNumber() {
        return cursor.scalar("lineNumber", LeafType.INT);
    }
}
