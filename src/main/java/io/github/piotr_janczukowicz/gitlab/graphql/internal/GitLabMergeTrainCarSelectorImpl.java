package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCarPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCarStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeTrainCarSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabMergeTrainCarSelectorImpl implements GitLabMergeTrainCarSelector {

    private final Cursor cursor;

    GitLabMergeTrainCarSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Integer duration() {
        return cursor.scalar("duration", LeafType.INT);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable Integer index() {
        return cursor.scalar("index", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> R mergeRequest(final Function<GitLabMergeRequestSelector, R> selection) {
        return cursor.requiredObject(
                "mergeRequest", child -> selection.apply(new GitLabMergeRequestSelectorImpl(child)));
    }

    @Override
    public @Nullable Instant mergedAt() {
        return cursor.scalar("mergedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R pipeline(final Function<GitLabPipelineSelector, R> selection) {
        return cursor.object("pipeline", child -> selection.apply(new GitLabPipelineSelectorImpl(child)));
    }

    @Override
    public GitLabCarStatus status() {
        return cursor.requiredScalar("status", LeafType.ofEnum(GitLabCarStatus::of, GitLabCarStatus.IDLE));
    }

    @Override
    public String targetBranch() {
        return cursor.requiredScalar("targetBranch", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R targetProject(final Function<GitLabProjectSelector, R> selection) {
        return cursor.requiredObject("targetProject", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> R user(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.requiredObject("user", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R userPermissions(final Function<GitLabCarPermissionsSelector, R> selection) {
        return cursor.requiredObject(
                "userPermissions", child -> selection.apply(new GitLabCarPermissionsSelectorImpl(child)));
    }
}
