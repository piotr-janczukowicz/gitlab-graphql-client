package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiInputsFieldSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineSchedulePermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineScheduleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineScheduleVariableSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineSelector;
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

final class GitLabPipelineScheduleSelectorImpl implements GitLabPipelineScheduleSelector {

    private final Cursor cursor;

    GitLabPipelineScheduleSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean active() {
        return cursor.requiredScalar("active", LeafType.BOOLEAN);
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public String cron() {
        return cursor.requiredScalar("cron", LeafType.STRING);
    }

    @Override
    public String cronTimezone() {
        return cursor.requiredScalar("cronTimezone", LeafType.STRING);
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable String editPath() {
        return cursor.scalar("editPath", LeafType.STRING);
    }

    @Override
    public boolean forTag() {
        return cursor.requiredScalar("forTag", LeafType.BOOLEAN);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> inputs(
            final Paging paging, final Function<GitLabCiInputsFieldSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "inputs",
                child -> selection.apply(new GitLabCiInputsFieldSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R lastPipeline(final Function<GitLabPipelineSelector, R> selection) {
        return cursor.object("lastPipeline", child -> selection.apply(new GitLabPipelineSelectorImpl(child)));
    }

    @Override
    public @Nullable Instant nextRunAt() {
        return cursor.scalar("nextRunAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R owner(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("owner", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.object("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public @Nullable Instant realNextRun() {
        return cursor.scalar("realNextRun", LeafType.INSTANT);
    }

    @Override
    public @Nullable String ref() {
        return cursor.scalar("ref", LeafType.STRING);
    }

    @Override
    public @Nullable String refForDisplay() {
        return cursor.scalar("refForDisplay", LeafType.STRING);
    }

    @Override
    public @Nullable String refPath() {
        return cursor.scalar("refPath", LeafType.STRING);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> R userPermissions(
            final Function<GitLabPipelineSchedulePermissionsSelector, R> selection) {
        return cursor.requiredObject(
                "userPermissions", child -> selection.apply(new GitLabPipelineSchedulePermissionsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> variables(
            final Paging paging, final Function<GitLabPipelineScheduleVariableSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "variables",
                child -> selection.apply(new GitLabPipelineScheduleVariableSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }
}
