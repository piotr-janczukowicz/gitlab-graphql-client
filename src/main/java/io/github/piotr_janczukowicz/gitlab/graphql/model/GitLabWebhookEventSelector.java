package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabWebhookEventSelector {

    Instant createdAt();

    @Nullable Double executionDuration();

    String id();

    @Nullable String internalErrorMessage();

    boolean oversize();

    @Nullable String requestData();

    <R extends @Nullable Object> List<R> requestHeaders(Function<GitLabWebhookEventHeaderTypeSelector, R> selection);

    @Nullable String responseBody();

    <R extends @Nullable Object> List<R> responseHeaders(Function<GitLabWebhookEventHeaderTypeSelector, R> selection);

    @Nullable String responseStatus();

    @Nullable String trigger();

    @Nullable String url();
}
