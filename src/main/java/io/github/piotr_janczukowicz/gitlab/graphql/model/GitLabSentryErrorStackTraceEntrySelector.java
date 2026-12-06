package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabSentryErrorStackTraceEntrySelector {

    @Nullable String col();

    @Nullable String fileName();

    @Nullable String function();

    @Nullable String line();

    <R extends @Nullable Object> List<R> traceContext(
            Function<GitLabSentryErrorStackTraceContextSelector, R> selection);
}
