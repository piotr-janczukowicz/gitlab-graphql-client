package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoMessageKind;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoMessageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowCheckpointWriteSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowEventMessagesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowEventMessagesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowEventSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowStatus;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDuoWorkflowEventSelectorImpl implements GitLabDuoWorkflowEventSelector {

    private final Cursor cursor;

    GitLabDuoWorkflowEventSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Deprecated(since = "18.7")
    @Override
    public @Nullable String checkpoint() {
        return cursor.scalar("checkpoint", LeafType.STRING);
    }

    @Override
    public @Nullable String checkpointNs() {
        return cursor.scalar("checkpointNs", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> checkpointWrites(
            final Function<GitLabDuoWorkflowCheckpointWriteSelector, R> selection) {
        return cursor.list(
                "checkpointWrites", child -> selection.apply(new GitLabDuoWorkflowCheckpointWriteSelectorImpl(child)));
    }

    @Override
    public @Nullable String compressedCheckpoint() {
        return cursor.scalar("compressedCheckpoint", LeafType.STRING);
    }

    @Override
    public int currentThread() {
        return cursor.requiredScalar("currentThread", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> List<R> duoMessages(final Function<GitLabDuoMessageSelector, R> selection) {
        return cursor.list("duoMessages", child -> selection.apply(new GitLabDuoMessageSelectorImpl(child)));
    }

    @Override
    public List<String> errors() {
        return cursor.scalarList("errors", LeafType.STRING);
    }

    @Override
    public String executionStatus() {
        return cursor.requiredScalar("executionStatus", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R lastDuoMessage(
            final Function<GitLabDuoMessageSelector, R> selection) {
        return cursor.object("lastDuoMessage", child -> selection.apply(new GitLabDuoMessageSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R latestTodoDuoMessage(
            final Function<GitLabDuoMessageSelector, R> selection) {
        return cursor.object("latestTodoDuoMessage", child -> selection.apply(new GitLabDuoMessageSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> messages(
            final Paging paging,
            final GitLabDuoWorkflowEventMessagesFilter filter,
            final Function<GitLabDuoMessageSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "messages",
                child -> selection.apply(new GitLabDuoMessageSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of("includePendingRequests", "Boolean", filter.includePendingRequests()),
                Argument.of("kinds", "[DuoMessageKind!]", filter.kinds(), GitLabDuoMessageKind::value),
                Argument.of("search", "String", filter.search()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> messages(
            final Paging paging, final Function<GitLabDuoMessageSelector, R> selection) {
        return messages(
                paging, GitLabDuoWorkflowEventMessagesFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable String metadata() {
        return cursor.scalar("metadata", LeafType.STRING);
    }

    @Override
    public @Nullable String parentTs() {
        return cursor.scalar("parentTs", LeafType.STRING);
    }

    @Override
    public @Nullable String threadTs() {
        return cursor.scalar("threadTs", LeafType.STRING);
    }

    @Override
    public @Nullable String workflowDefinition() {
        return cursor.scalar("workflowDefinition", LeafType.STRING);
    }

    @Override
    public @Nullable String workflowGoal() {
        return cursor.scalar("workflowGoal", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabDuoWorkflowStatus workflowStatus() {
        return cursor.scalar(
                "workflowStatus", LeafType.ofEnum(GitLabDuoWorkflowStatus::of, GitLabDuoWorkflowStatus.CREATED));
    }
}
