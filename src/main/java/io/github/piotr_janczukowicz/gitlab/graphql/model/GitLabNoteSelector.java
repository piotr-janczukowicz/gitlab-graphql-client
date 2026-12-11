package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabNoteSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R agentPresence(
            Function<GitLabDuoWorkflowAgentPresenceSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable GitLabDuoWorkflowAgentSessionAction agentSessionAction();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String agentSessionFailureReason();

    <R extends @Nullable Object> @Nullable R author(Function<GitLabUserCoreSelector, R> selection);

    @Nullable Boolean authorIsContributor();

    <R extends @Nullable Object> Connection<R> awardEmoji(
            Paging paging, Function<GitLabAwardEmojiSelector, R> selection);

    String body();

    String bodyFirstLineHtml();

    @Nullable String bodyHtml();

    Instant createdAt();

    <R extends @Nullable Object> @Nullable R discussion(Function<GitLabDiscussionSelector, R> selection);

    <R extends @Nullable Object> @Nullable R duoCreatedSession(Function<GitLabDuoWorkflowSelector, R> selection);

    <R extends @Nullable Object> @Nullable R duoTriggeredSession(Function<GitLabDuoWorkflowSelector, R> selection);

    <R extends @Nullable Object> Connection<R> duoWorkflowLinks(
            Paging paging,
            GitLabNoteDuoWorkflowLinksFilter filter,
            Function<GitLabDuoWorkflowNoteLinkSelector, R> selection);

    <R extends @Nullable Object> Connection<R> duoWorkflowLinks(
            Paging paging, Function<GitLabDuoWorkflowNoteLinkSelector, R> selection);

    @Nullable String externalAuthor();

    String id();

    @Nullable Boolean imported();

    @Nullable Boolean internal();

    @Nullable Instant lastEditedAt();

    <R extends @Nullable Object> @Nullable R lastEditedBy(Function<GitLabUserCoreSelector, R> selection);

    @Nullable String maxAccessLevelOfAuthor();

    @Nullable Integer noteableId();

    String noteableType();

    <R extends @Nullable Object> @Nullable R position(Function<GitLabDiffPositionSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R postingUser(Function<GitLabUserCoreSelector, R> selection);

    <R extends @Nullable Object> @Nullable R project(Function<GitLabProjectSelector, R> selection);

    boolean resolvable();

    boolean resolved();

    @Nullable Instant resolvedAt();

    <R extends @Nullable Object> @Nullable R resolvedBy(Function<GitLabUserCoreSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String reviewId();

    <R extends @Nullable Object> Connection<R> suggestions(
            Paging paging, Function<GitLabSuggestionSelector, R> selection);

    boolean system();

    @Nullable String systemNoteIconName();

    <R extends @Nullable Object> @Nullable R systemNoteMetadata(
            Function<GitLabSystemNoteMetadataSelector, R> selection);

    Instant updatedAt();

    @Nullable String url();

    <R extends @Nullable Object> R userPermissions(Function<GitLabNotePermissionsSelector, R> selection);
}
