package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabProjectComplianceViolationSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiAuditEvent(Function<GitLabAiAuditEventSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String aiAuditEventId();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R aiGovernanceSession(
            Function<GitLabAiGovernanceSessionSelector, R> selection);

    <R extends @Nullable Object> R auditEvent(Function<GitLabAuditEventSelector, R> selection);

    <R extends @Nullable Object> Connection<R> commenters(Paging paging, Function<GitLabUserCoreSelector, R> selection);

    <R extends @Nullable Object> R complianceControl(
            Function<GitLabComplianceRequirementsControlSelector, R> selection);

    Instant createdAt();

    <R extends @Nullable Object> Connection<R> discussions(
            Paging paging, Function<GitLabDiscussionSelector, R> selection);

    String id();

    <R extends @Nullable Object> Connection<R> issues(Paging paging, Function<GitLabIssueSelector, R> selection);

    @Nullable String name();

    <R extends @Nullable Object> Connection<R> notes(
            Paging paging,
            GitLabProjectComplianceViolationNotesFilter filter,
            Function<GitLabNoteSelector, R> selection);

    <R extends @Nullable Object> Connection<R> notes(Paging paging, Function<GitLabNoteSelector, R> selection);

    <R extends @Nullable Object> R project(Function<GitLabProjectSelector, R> selection);

    GitLabComplianceViolationStatus status();

    @Nullable String webUrl();
}
