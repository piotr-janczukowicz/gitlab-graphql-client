package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabObservabilityLogSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabObservabilityLogSelectorImpl implements GitLabObservabilityLogSelector {

    private final Cursor cursor;

    GitLabObservabilityLogSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String fingerprint() {
        return cursor.requiredScalar("fingerprint", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R issue(final Function<GitLabIssueSelector, R> selection) {
        return cursor.requiredObject("issue", child -> selection.apply(new GitLabIssueSelectorImpl(child)));
    }

    @Override
    public String serviceName() {
        return cursor.requiredScalar("serviceName", LeafType.STRING);
    }

    @Override
    public int severityNumber() {
        return cursor.requiredScalar("severityNumber", LeafType.INT);
    }

    @Override
    public Instant timestamp() {
        return cursor.requiredScalar("timestamp", LeafType.INSTANT);
    }

    @Override
    public String traceIdentifier() {
        return cursor.requiredScalar("traceIdentifier", LeafType.STRING);
    }
}
