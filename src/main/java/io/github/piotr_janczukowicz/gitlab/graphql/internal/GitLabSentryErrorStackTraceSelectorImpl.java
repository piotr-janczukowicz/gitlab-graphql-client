package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSentryErrorStackTraceEntrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSentryErrorStackTraceSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSentryErrorStackTraceSelectorImpl implements GitLabSentryErrorStackTraceSelector {

    private final Cursor cursor;

    GitLabSentryErrorStackTraceSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String dateReceived() {
        return cursor.requiredScalar("dateReceived", LeafType.STRING);
    }

    @Override
    public String issueId() {
        return cursor.requiredScalar("issueId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> stackTraceEntries(
            final Function<GitLabSentryErrorStackTraceEntrySelector, R> selection) {
        return cursor.requiredList(
                "stackTraceEntries", child -> selection.apply(new GitLabSentryErrorStackTraceEntrySelectorImpl(child)));
    }
}
