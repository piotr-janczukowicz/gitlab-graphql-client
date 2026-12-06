package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobArtifactSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobInterfaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobKind;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobTraceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiStageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDetailedStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJobPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineInterfaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectInterfaceSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCiJobInterfaceSelectorImpl implements GitLabCiJobInterfaceSelector {

    private final Cursor cursor;

    GitLabCiJobInterfaceSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Boolean active() {
        return cursor.scalar("active", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean allowFailure() {
        return cursor.scalar("allowFailure", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> artifacts(
            final Paging paging, final Function<GitLabCiJobArtifactSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "artifacts",
                child -> selection.apply(new GitLabCiJobArtifactSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public @Nullable String browseArtifactsPath() {
        return cursor.scalar("browseArtifactsPath", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean canPlayJob() {
        return cursor.scalar("canPlayJob", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean cancelable() {
        return cursor.scalar("cancelable", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String commitPath() {
        return cursor.scalar("commitPath", LeafType.STRING);
    }

    @Override
    public @Nullable Double coverage() {
        return cursor.scalar("coverage", LeafType.FLOAT);
    }

    @Override
    public @Nullable Instant createdAt() {
        return cursor.scalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Boolean createdByTag() {
        return cursor.scalar("createdByTag", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R detailedStatus(
            final Function<GitLabDetailedStatusSelector, R> selection) {
        return cursor.object("detailedStatus", child -> selection.apply(new GitLabDetailedStatusSelectorImpl(child)));
    }

    @Override
    public @Nullable Integer duration() {
        return cursor.scalar("duration", LeafType.INT);
    }

    @Override
    public @Nullable Instant erasedAt() {
        return cursor.scalar("erasedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Integer exitCode() {
        return cursor.scalar("exitCode", LeafType.INT);
    }

    @Override
    public @Nullable String failureMessage() {
        return cursor.scalar("failureMessage", LeafType.STRING);
    }

    @Override
    public @Nullable Instant finishedAt() {
        return cursor.scalar("finishedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String id() {
        return cursor.scalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabCiJobKind kind() {
        return cursor.scalar("kind", LeafType.ofEnum(GitLabCiJobKind::of, GitLabCiJobKind.BUILD));
    }

    @Override
    public @Nullable Boolean manualJob() {
        return cursor.scalar("manualJob", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R pipeline(
            final Function<GitLabPipelineInterfaceSelector, R> selection) {
        return cursor.object("pipeline", child -> selection.apply(new GitLabPipelineInterfaceSelectorImpl(child)));
    }

    @Override
    public @Nullable String playPath() {
        return cursor.scalar("playPath", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean playable() {
        return cursor.scalar("playable", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R project(
            final Function<GitLabProjectInterfaceSelector, R> selection) {
        return cursor.object("project", child -> selection.apply(new GitLabProjectInterfaceSelectorImpl(child)));
    }

    @Override
    public @Nullable Instant queuedAt() {
        return cursor.scalar("queuedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Double queuedDuration() {
        return cursor.scalar("queuedDuration", LeafType.FLOAT);
    }

    @Override
    public @Nullable String refName() {
        return cursor.scalar("refName", LeafType.STRING);
    }

    @Override
    public @Nullable String refPath() {
        return cursor.scalar("refPath", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean retried() {
        return cursor.scalar("retried", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String retryPath() {
        return cursor.scalar("retryPath", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean retryable() {
        return cursor.scalar("retryable", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R runner(final Function<GitLabCiRunnerSelector, R> selection) {
        return cursor.object("runner", child -> selection.apply(new GitLabCiRunnerSelectorImpl(child)));
    }

    @Override
    public @Nullable Boolean scheduled() {
        return cursor.scalar("scheduled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Instant scheduledAt() {
        return cursor.scalar("scheduledAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String schedulingType() {
        return cursor.scalar("schedulingType", LeafType.STRING);
    }

    @Override
    public @Nullable String shortSha() {
        return cursor.scalar("shortSha", LeafType.STRING);
    }

    @Override
    public @Nullable String source() {
        return cursor.scalar("source", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R stage(final Function<GitLabCiStageSelector, R> selection) {
        return cursor.object("stage", child -> selection.apply(new GitLabCiStageSelectorImpl(child)));
    }

    @Override
    public @Nullable Instant startedAt() {
        return cursor.scalar("startedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable GitLabCiJobStatus status() {
        return cursor.scalar("status", LeafType.ofEnum(GitLabCiJobStatus::of, GitLabCiJobStatus.CREATED));
    }

    @Override
    public @Nullable Boolean stuck() {
        return cursor.scalar("stuck", LeafType.BOOLEAN);
    }

    @Override
    public List<String> tags() {
        return cursor.scalarList("tags", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R trace(final Function<GitLabCiJobTraceSelector, R> selection) {
        return cursor.object("trace", child -> selection.apply(new GitLabCiJobTraceSelectorImpl(child)));
    }

    @Override
    public @Nullable Boolean triggered() {
        return cursor.scalar("triggered", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R userPermissions(
            final Function<GitLabJobPermissionsSelector, R> selection) {
        return cursor.object("userPermissions", child -> selection.apply(new GitLabJobPermissionsSelectorImpl(child)));
    }

    @Override
    public @Nullable String webPath() {
        return cursor.scalar("webPath", LeafType.STRING);
    }

    @Override
    public <S, R extends @Nullable Object> @Nullable R on(final Class<S> type, final Function<S, R> selection) {
        return Selectors.BRANCHES.on(cursor, GitLabCiJobInterfaceSelector.class, type, selection);
    }
}
