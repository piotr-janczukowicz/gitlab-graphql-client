package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiAuditEventSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceSessionMergeRequestLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceSessionNoteLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceSessionNoteLinksFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceSessionNoteLinksFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceSessionPipelineLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceSessionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceSessionSource;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceSessionTriggerEventType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceSessionUsageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceSessionWorkItemLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceSessionWorkflowLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiGovernanceSessionSelectorImpl implements GitLabAiGovernanceSessionSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String PARAM_PAGING = "paging";
    private static final String FIRST = "first";
    private static final String AFTER = "after";

    private final Cursor cursor;

    GitLabAiGovernanceSessionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String agentType() {
        return cursor.scalar("agentType", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> auditEvents(
            final Paging paging, final Function<GitLabAiAuditEventSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "auditEvents",
                child -> selection.apply(new GitLabAiAuditEventSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public @Nullable Integer auditEventsCount() {
        return cursor.scalar("auditEventsCount", LeafType.INT);
    }

    @Override
    public @Nullable String downloadPath() {
        return cursor.scalar("downloadPath", LeafType.STRING);
    }

    @Override
    public @Nullable String flowType() {
        return cursor.scalar("flowType", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> mergeRequestLinks(
            final Paging paging, final Function<GitLabAiGovernanceSessionMergeRequestLinkSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "mergeRequestLinks",
                child -> selection.apply(new GitLabAiGovernanceSessionMergeRequestLinkSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> noteLinks(
            final Paging paging,
            final GitLabAiGovernanceSessionNoteLinksFilter filter,
            final Function<GitLabAiGovernanceSessionNoteLinkSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, "filter");
        return cursor.page(
                "noteLinks",
                child -> selection.apply(new GitLabAiGovernanceSessionNoteLinkSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("excludeSessionEvents", "Boolean", filter.excludeSessionEvents()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> noteLinks(
            final Paging paging, final Function<GitLabAiGovernanceSessionNoteLinkSelector, R> selection) {
        return noteLinks(
                paging,
                GitLabAiGovernanceSessionNoteLinksFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pipelineLinks(
            final Paging paging, final Function<GitLabAiGovernanceSessionPipelineLinkSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "pipelineLinks",
                child -> selection.apply(new GitLabAiGovernanceSessionPipelineLinkSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.object("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public @Nullable String sessionId() {
        return cursor.scalar("sessionId", LeafType.STRING);
    }

    @Override
    public Instant sessionStartedAt() {
        return cursor.requiredScalar("sessionStartedAt", LeafType.INSTANT);
    }

    @Override
    public GitLabAiGovernanceSessionSource source() {
        return cursor.requiredScalar(
                "source",
                LeafType.ofEnum(GitLabAiGovernanceSessionSource::of, GitLabAiGovernanceSessionSource.GITLAB_DUO));
    }

    @Override
    public @Nullable GitLabAiGovernanceSessionTriggerEventType triggerEventType() {
        return cursor.scalar(
                "triggerEventType",
                LeafType.ofEnum(
                        GitLabAiGovernanceSessionTriggerEventType::of,
                        GitLabAiGovernanceSessionTriggerEventType.MENTION));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R triggeredBy(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("triggeredBy", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public @Nullable Integer unresolvedViolationsCount() {
        return cursor.scalar("unresolvedViolationsCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R usage(
            final Function<GitLabAiGovernanceSessionUsageSelector, R> selection) {
        return cursor.object("usage", child -> selection.apply(new GitLabAiGovernanceSessionUsageSelectorImpl(child)));
    }

    @Override
    public @Nullable Integer violationsCount() {
        return cursor.scalar("violationsCount", LeafType.INT);
    }

    @Override
    public @Nullable String webPath() {
        return cursor.scalar("webPath", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> workItemLinks(
            final Paging paging, final Function<GitLabAiGovernanceSessionWorkItemLinkSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "workItemLinks",
                child -> selection.apply(new GitLabAiGovernanceSessionWorkItemLinkSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> workflowLinks(
            final Paging paging, final Function<GitLabAiGovernanceSessionWorkflowLinkSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "workflowLinks",
                child -> selection.apply(new GitLabAiGovernanceSessionWorkflowLinkSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }
}
