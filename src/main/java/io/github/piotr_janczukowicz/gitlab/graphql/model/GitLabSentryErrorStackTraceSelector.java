package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabSentryErrorStackTraceSelector {

    String dateReceived();

    String issueId();

    <R extends @Nullable Object> List<R> stackTraceEntries(
            Function<GitLabSentryErrorStackTraceEntrySelector, R> selection);
}
