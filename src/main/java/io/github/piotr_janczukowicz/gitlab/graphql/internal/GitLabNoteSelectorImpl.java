package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAwardEmojiSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiffPositionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiscussionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowAgentPresenceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowAgentSessionAction;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowNoteLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowNoteLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNoteDuoWorkflowLinksFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNoteDuoWorkflowLinksFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNotePermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNoteSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSuggestionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSystemNoteMetadataSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabNoteSelectorImpl implements GitLabNoteSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String PARAM_PAGING = "paging";
    private static final String FIRST = "first";
    private static final String AFTER = "after";

    private final Cursor cursor;

    GitLabNoteSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R agentPresence(
            final Function<GitLabDuoWorkflowAgentPresenceSelector, R> selection) {
        return cursor.object(
                "agentPresence", child -> selection.apply(new GitLabDuoWorkflowAgentPresenceSelectorImpl(child)));
    }

    @Override
    public @Nullable GitLabDuoWorkflowAgentSessionAction agentSessionAction() {
        return cursor.scalar(
                "agentSessionAction",
                LeafType.ofEnum(GitLabDuoWorkflowAgentSessionAction::of, GitLabDuoWorkflowAgentSessionAction.STARTED));
    }

    @Override
    public @Nullable String agentSessionFailureReason() {
        return cursor.scalar("agentSessionFailureReason", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R author(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("author", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public @Nullable Boolean authorIsContributor() {
        return cursor.scalar("authorIsContributor", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> awardEmoji(
            final Paging paging, final Function<GitLabAwardEmojiSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "awardEmoji",
                child -> selection.apply(new GitLabAwardEmojiSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public String body() {
        return cursor.requiredScalar("body", LeafType.STRING);
    }

    @Override
    public String bodyFirstLineHtml() {
        return cursor.requiredScalar("bodyFirstLineHtml", LeafType.STRING);
    }

    @Override
    public @Nullable String bodyHtml() {
        return cursor.scalar("bodyHtml", LeafType.STRING);
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R discussion(final Function<GitLabDiscussionSelector, R> selection) {
        return cursor.object("discussion", child -> selection.apply(new GitLabDiscussionSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R duoCreatedSession(
            final Function<GitLabDuoWorkflowSelector, R> selection) {
        return cursor.object("duoCreatedSession", child -> selection.apply(new GitLabDuoWorkflowSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R duoTriggeredSession(
            final Function<GitLabDuoWorkflowSelector, R> selection) {
        return cursor.object("duoTriggeredSession", child -> selection.apply(new GitLabDuoWorkflowSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> duoWorkflowLinks(
            final Paging paging,
            final GitLabNoteDuoWorkflowLinksFilter filter,
            final Function<GitLabDuoWorkflowNoteLinkSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, "filter");
        return cursor.page(
                "duoWorkflowLinks",
                child -> selection.apply(new GitLabDuoWorkflowNoteLinkSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        "linkType",
                        "DuoWorkflowNoteLinkType",
                        filter.linkType(),
                        GitLabDuoWorkflowNoteLinkType::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> duoWorkflowLinks(
            final Paging paging, final Function<GitLabDuoWorkflowNoteLinkSelector, R> selection) {
        return duoWorkflowLinks(
                paging, GitLabNoteDuoWorkflowLinksFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable String externalAuthor() {
        return cursor.scalar("externalAuthor", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean imported() {
        return cursor.scalar("imported", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean internal() {
        return cursor.scalar("internal", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Instant lastEditedAt() {
        return cursor.scalar("lastEditedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R lastEditedBy(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("lastEditedBy", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public @Nullable String maxAccessLevelOfAuthor() {
        return cursor.scalar("maxAccessLevelOfAuthor", LeafType.STRING);
    }

    @Override
    public @Nullable Integer noteableId() {
        return cursor.scalar("noteableId", LeafType.INT);
    }

    @Override
    public String noteableType() {
        return cursor.requiredScalar("noteableType", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R position(final Function<GitLabDiffPositionSelector, R> selection) {
        return cursor.object("position", child -> selection.apply(new GitLabDiffPositionSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R postingUser(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("postingUser", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.object("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public boolean resolvable() {
        return cursor.requiredScalar("resolvable", LeafType.BOOLEAN);
    }

    @Override
    public boolean resolved() {
        return cursor.requiredScalar("resolved", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Instant resolvedAt() {
        return cursor.scalar("resolvedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R resolvedBy(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("resolvedBy", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public @Nullable String reviewId() {
        return cursor.scalar("reviewId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> suggestions(
            final Paging paging, final Function<GitLabSuggestionSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "suggestions",
                child -> selection.apply(new GitLabSuggestionSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public boolean system() {
        return cursor.requiredScalar("system", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String systemNoteIconName() {
        return cursor.scalar("systemNoteIconName", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R systemNoteMetadata(
            final Function<GitLabSystemNoteMetadataSelector, R> selection) {
        return cursor.object(
                "systemNoteMetadata", child -> selection.apply(new GitLabSystemNoteMetadataSelectorImpl(child)));
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String url() {
        return cursor.scalar("url", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R userPermissions(final Function<GitLabNotePermissionsSelector, R> selection) {
        return cursor.requiredObject(
                "userPermissions", child -> selection.apply(new GitLabNotePermissionsSelectorImpl(child)));
    }
}
