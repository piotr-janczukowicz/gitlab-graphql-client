package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNoteSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoActionEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoStateEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoTargetEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTodoableSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabTodoSelectorImpl implements GitLabTodoSelector {

    private final Cursor cursor;

    GitLabTodoSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public GitLabTodoActionEnum action() {
        return cursor.requiredScalar(
                "action", LeafType.ofEnum(GitLabTodoActionEnum::of, GitLabTodoActionEnum.ASSIGNED));
    }

    @Override
    public <R extends @Nullable Object> R author(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.requiredObject("author", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public String body() {
        return cursor.requiredScalar("body", LeafType.STRING);
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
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
    public @Nullable String memberAccessType() {
        return cursor.scalar("memberAccessType", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R note(final Function<GitLabNoteSelector, R> selection) {
        return cursor.object("note", child -> selection.apply(new GitLabNoteSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R pipeline(final Function<GitLabPipelineSelector, R> selection) {
        return cursor.object("pipeline", child -> selection.apply(new GitLabPipelineSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.object("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public @Nullable String reviewId() {
        return cursor.scalar("reviewId", LeafType.STRING);
    }

    @Override
    public @Nullable Instant snoozedUntil() {
        return cursor.scalar("snoozedUntil", LeafType.INSTANT);
    }

    @Override
    public GitLabTodoStateEnum state() {
        return cursor.requiredScalar("state", LeafType.ofEnum(GitLabTodoStateEnum::of, GitLabTodoStateEnum.PENDING));
    }

    @Deprecated(since = "17.4")
    @Override
    public <R extends @Nullable Object> R target(final Function<GitLabTodoableSelector, R> selection) {
        return cursor.requiredObject("target", child -> selection.apply(new GitLabTodoableSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R targetEntity(final Function<GitLabTodoableSelector, R> selection) {
        return cursor.object("targetEntity", child -> selection.apply(new GitLabTodoableSelectorImpl(child)));
    }

    @Override
    public GitLabTodoTargetEnum targetType() {
        return cursor.requiredScalar(
                "targetType", LeafType.ofEnum(GitLabTodoTargetEnum::of, GitLabTodoTargetEnum.COMMIT));
    }

    @Override
    public @Nullable String targetUrl() {
        return cursor.scalar("targetUrl", LeafType.STRING);
    }

    @Override
    public @Nullable String transferFailedRetryUrl() {
        return cursor.scalar("transferFailedRetryUrl", LeafType.STRING);
    }

    @Override
    public @Nullable String transferFailureReason() {
        return cursor.scalar("transferFailureReason", LeafType.STRING);
    }
}
