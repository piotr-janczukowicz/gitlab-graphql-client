package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabAiMessageSelector {

    @Nullable Integer chunkId();

    @Nullable String content();

    @Nullable String contentHtml();

    List<String> errors();

    <R extends @Nullable Object> @Nullable R extras(Function<GitLabAiMessageExtrasSelector, R> selection);

    @Nullable String id();

    @Nullable String requestId();

    GitLabAiMessageRole role();

    @Nullable String threadId();

    Instant timestamp();

    @Nullable GitLabAiMessageType type();
}
