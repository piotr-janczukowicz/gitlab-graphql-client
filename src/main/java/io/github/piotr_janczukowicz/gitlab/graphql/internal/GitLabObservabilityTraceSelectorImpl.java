package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabObservabilityTraceSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabObservabilityTraceSelectorImpl implements GitLabObservabilityTraceSelector {

    private final Cursor cursor;

    GitLabObservabilityTraceSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> R issue(final Function<GitLabIssueSelector, R> selection) {
        return cursor.requiredObject("issue", child -> selection.apply(new GitLabIssueSelectorImpl(child)));
    }

    @Override
    public String traceIdentifier() {
        return cursor.requiredScalar("traceIdentifier", LeafType.STRING);
    }
}
