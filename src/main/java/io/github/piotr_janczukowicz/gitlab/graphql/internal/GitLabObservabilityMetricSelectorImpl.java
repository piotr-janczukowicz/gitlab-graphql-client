package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabObservabilityMetricSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabObservabilityMetricSelectorImpl implements GitLabObservabilityMetricSelector {

    private final Cursor cursor;

    GitLabObservabilityMetricSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R issue(final Function<GitLabIssueSelector, R> selection) {
        return cursor.object("issue", child -> selection.apply(new GitLabIssueSelectorImpl(child)));
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public String type() {
        return cursor.requiredScalar("type", LeafType.STRING);
    }
}
