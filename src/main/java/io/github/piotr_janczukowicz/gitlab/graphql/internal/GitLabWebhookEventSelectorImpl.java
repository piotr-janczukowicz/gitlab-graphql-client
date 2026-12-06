package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWebhookEventHeaderTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWebhookEventSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWebhookEventSelectorImpl implements GitLabWebhookEventSelector {

    private final Cursor cursor;

    GitLabWebhookEventSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Double executionDuration() {
        return cursor.scalar("executionDuration", LeafType.FLOAT);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String internalErrorMessage() {
        return cursor.scalar("internalErrorMessage", LeafType.STRING);
    }

    @Override
    public boolean oversize() {
        return cursor.requiredScalar("oversize", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String requestData() {
        return cursor.scalar("requestData", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> requestHeaders(
            final Function<GitLabWebhookEventHeaderTypeSelector, R> selection) {
        return cursor.list(
                "requestHeaders", child -> selection.apply(new GitLabWebhookEventHeaderTypeSelectorImpl(child)));
    }

    @Override
    public @Nullable String responseBody() {
        return cursor.scalar("responseBody", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> responseHeaders(
            final Function<GitLabWebhookEventHeaderTypeSelector, R> selection) {
        return cursor.list(
                "responseHeaders", child -> selection.apply(new GitLabWebhookEventHeaderTypeSelectorImpl(child)));
    }

    @Override
    public @Nullable String responseStatus() {
        return cursor.scalar("responseStatus", LeafType.STRING);
    }

    @Override
    public @Nullable String trigger() {
        return cursor.scalar("trigger", LeafType.STRING);
    }

    @Override
    public @Nullable String url() {
        return cursor.scalar("url", LeafType.STRING);
    }
}
