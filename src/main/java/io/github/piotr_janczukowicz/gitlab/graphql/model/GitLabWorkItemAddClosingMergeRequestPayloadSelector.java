package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabWorkItemAddClosingMergeRequestPayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R closingMergeRequest(
            Function<GitLabWorkItemClosingMergeRequestSelector, R> selection);

    List<String> errors();

    <R extends @Nullable Object> @Nullable R workItem(Function<GitLabWorkItemSelector, R> selection);
}
