package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetErrorTrackingStackTraceContextSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemWidgetErrorTrackingStackTraceContextSelectorImpl
        implements GitLabWorkItemWidgetErrorTrackingStackTraceContextSelector {

    private final Cursor cursor;

    GitLabWorkItemWidgetErrorTrackingStackTraceContextSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String line() {
        return cursor.scalar("line", LeafType.STRING);
    }

    @Override
    public @Nullable Integer lineNumber() {
        return cursor.scalar("lineNumber", LeafType.INT);
    }
}
