package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowAgentPresenceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemAiSessionBuildState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetAiSessionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemWidgetAiSessionSelectorImpl implements GitLabWorkItemWidgetAiSessionSelector {

    private final Cursor cursor;

    GitLabWorkItemWidgetAiSessionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R agentPresence(
            final Function<GitLabDuoWorkflowAgentPresenceSelector, R> selection) {
        return cursor.object(
                "agentPresence", child -> selection.apply(new GitLabDuoWorkflowAgentPresenceSelectorImpl(child)));
    }

    @Override
    public @Nullable String agentPresenceHumanStatus() {
        return cursor.scalar("agentPresenceHumanStatus", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabDuoWorkflowStatus agentPresenceStatus() {
        return cursor.scalar(
                "agentPresenceStatus", LeafType.ofEnum(GitLabDuoWorkflowStatus::of, GitLabDuoWorkflowStatus.CREATED));
    }

    @Override
    public <R extends @Nullable Object> List<R> buildMergeRequests(
            final Function<GitLabMergeRequestSelector, R> selection) {
        return cursor.list("buildMergeRequests", child -> selection.apply(new GitLabMergeRequestSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R buildSession(
            final Function<GitLabDuoWorkflowSelector, R> selection) {
        return cursor.object("buildSession", child -> selection.apply(new GitLabDuoWorkflowSelectorImpl(child)));
    }

    @Override
    public @Nullable GitLabWorkItemAiSessionBuildState buildState() {
        return cursor.scalar(
                "buildState",
                LeafType.ofEnum(GitLabWorkItemAiSessionBuildState::of, GitLabWorkItemAiSessionBuildState.DEVELOPING));
    }

    @Override
    public @Nullable Boolean canReadDuoWorkflows() {
        return cursor.scalar("canReadDuoWorkflows", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> duoWorkflows(
            final Paging paging, final Function<GitLabDuoWorkflowSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "duoWorkflows",
                child -> selection.apply(new GitLabDuoWorkflowSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public @Nullable GitLabWorkItemWidgetType type() {
        return cursor.scalar(
                "type", LeafType.ofEnum(GitLabWorkItemWidgetType::of, GitLabWorkItemWidgetType.AGENT_PLAN));
    }
}
