package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAuditEventSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAuditEventSelectorImpl implements GitLabAuditEventSelector {

    private final Cursor cursor;

    GitLabAuditEventSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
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
    public @Nullable String details() {
        return cursor.scalar("details", LeafType.STRING);
    }

    @Override
    public @Nullable String entityId() {
        return cursor.scalar("entityId", LeafType.STRING);
    }

    @Override
    public @Nullable String entityPath() {
        return cursor.scalar("entityPath", LeafType.STRING);
    }

    @Override
    public @Nullable String entityType() {
        return cursor.scalar("entityType", LeafType.STRING);
    }

    @Override
    public @Nullable String eventName() {
        return cursor.scalar("eventName", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R group(final Function<GitLabGroupSelector, R> selection) {
        return cursor.object("group", child -> selection.apply(new GitLabGroupSelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String ipAddress() {
        return cursor.scalar("ipAddress", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.object("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public @Nullable String targetDetails() {
        return cursor.scalar("targetDetails", LeafType.STRING);
    }

    @Override
    public @Nullable String targetId() {
        return cursor.scalar("targetId", LeafType.STRING);
    }

    @Override
    public @Nullable String targetType() {
        return cursor.scalar("targetType", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R user(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("user", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }
}
