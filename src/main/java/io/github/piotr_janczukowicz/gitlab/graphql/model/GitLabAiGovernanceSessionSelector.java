package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabAiGovernanceSessionSelector {

    @Nullable String agentType();

    <R extends @Nullable Object> Connection<R> auditEvents(
            Paging paging, Function<GitLabAiAuditEventSelector, R> selection);

    @Nullable Integer auditEventsCount();

    @Nullable String downloadPath();

    @Nullable String flowType();

    String id();

    <R extends @Nullable Object> Connection<R> mergeRequestLinks(
            Paging paging, Function<GitLabAiGovernanceSessionMergeRequestLinkSelector, R> selection);

    <R extends @Nullable Object> Connection<R> noteLinks(
            Paging paging,
            GitLabAiGovernanceSessionNoteLinksFilter filter,
            Function<GitLabAiGovernanceSessionNoteLinkSelector, R> selection);

    <R extends @Nullable Object> Connection<R> noteLinks(
            Paging paging, Function<GitLabAiGovernanceSessionNoteLinkSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pipelineLinks(
            Paging paging, Function<GitLabAiGovernanceSessionPipelineLinkSelector, R> selection);

    <R extends @Nullable Object> @Nullable R project(Function<GitLabProjectSelector, R> selection);

    @Nullable String sessionId();

    Instant sessionStartedAt();

    GitLabAiGovernanceSessionSource source();

    @Nullable GitLabAiGovernanceSessionTriggerEventType triggerEventType();

    <R extends @Nullable Object> @Nullable R triggeredBy(Function<GitLabUserCoreSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Integer unresolvedViolationsCount();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R usage(Function<GitLabAiGovernanceSessionUsageSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Integer violationsCount();

    @Nullable String webPath();

    <R extends @Nullable Object> Connection<R> workItemLinks(
            Paging paging, Function<GitLabAiGovernanceSessionWorkItemLinkSelector, R> selection);

    <R extends @Nullable Object> Connection<R> workflowLinks(
            Paging paging, Function<GitLabAiGovernanceSessionWorkflowLinkSelector, R> selection);
}
