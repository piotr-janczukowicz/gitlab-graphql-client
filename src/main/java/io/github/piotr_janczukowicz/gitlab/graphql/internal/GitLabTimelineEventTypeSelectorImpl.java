package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIssueSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNoteSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimelineEventTagTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimelineEventTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabTimelineEventTypeSelectorImpl implements GitLabTimelineEventTypeSelector {

    private final Cursor cursor;

    GitLabTimelineEventTypeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String action() {
        return cursor.requiredScalar("action", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R author(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("author", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public boolean editable() {
        return cursor.requiredScalar("editable", LeafType.BOOLEAN);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R incident(final Function<GitLabIssueSelector, R> selection) {
        return cursor.requiredObject("incident", child -> selection.apply(new GitLabIssueSelectorImpl(child)));
    }

    @Override
    public @Nullable String note() {
        return cursor.scalar("note", LeafType.STRING);
    }

    @Override
    public @Nullable String noteHtml() {
        return cursor.scalar("noteHtml", LeafType.STRING);
    }

    @Override
    public Instant occurredAt() {
        return cursor.requiredScalar("occurredAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R promotedFromNote(final Function<GitLabNoteSelector, R> selection) {
        return cursor.object("promotedFromNote", child -> selection.apply(new GitLabNoteSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> timelineEventTags(
            final Paging paging, final Function<GitLabTimelineEventTagTypeSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "timelineEventTags",
                child -> selection.apply(new GitLabTimelineEventTagTypeSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R updatedByUser(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("updatedByUser", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }
}
