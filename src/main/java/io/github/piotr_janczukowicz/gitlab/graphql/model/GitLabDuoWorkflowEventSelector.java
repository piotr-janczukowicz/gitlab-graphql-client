package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabDuoWorkflowEventSelector {

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.7")
    @Nullable String checkpoint();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String checkpointNs();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> checkpointWrites(
            Function<GitLabDuoWorkflowCheckpointWriteSelector, R> selection);

    @Nullable String compressedCheckpoint();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    int currentThread();

    <R extends @Nullable Object> List<R> duoMessages(Function<GitLabDuoMessageSelector, R> selection);

    List<String> errors();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    String executionStatus();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R lastDuoMessage(Function<GitLabDuoMessageSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R latestTodoDuoMessage(Function<GitLabDuoMessageSelector, R> selection);

    <R extends @Nullable Object> Connection<R> messages(
            Paging paging,
            GitLabDuoWorkflowEventMessagesFilter filter,
            Function<GitLabDuoMessageSelector, R> selection);

    <R extends @Nullable Object> Connection<R> messages(Paging paging, Function<GitLabDuoMessageSelector, R> selection);

    @Nullable String metadata();

    @Nullable String parentTs();

    @Nullable String threadTs();

    @Nullable String workflowDefinition();

    @Nullable String workflowGoal();

    @Nullable GitLabDuoWorkflowStatus workflowStatus();
}
