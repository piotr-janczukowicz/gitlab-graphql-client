package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiPipelineCreationRequestSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiPipelineCreationStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCiPipelineCreationRequestSelectorImpl implements GitLabCiPipelineCreationRequestSelector {

    private final Cursor cursor;

    GitLabCiPipelineCreationRequestSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String error() {
        return cursor.scalar("error", LeafType.STRING);
    }

    @Override
    public @Nullable String id() {
        return cursor.scalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R pipeline(final Function<GitLabPipelineSelector, R> selection) {
        return cursor.object("pipeline", child -> selection.apply(new GitLabPipelineSelectorImpl(child)));
    }

    @Override
    public @Nullable String pipelineId() {
        return cursor.scalar("pipelineId", LeafType.STRING);
    }

    @Override
    public GitLabCiPipelineCreationStatus status() {
        return cursor.requiredScalar(
                "status", LeafType.ofEnum(GitLabCiPipelineCreationStatus::of, GitLabCiPipelineCreationStatus.FAILED));
    }

    @Override
    public boolean userInitiated() {
        return cursor.requiredScalar("userInitiated", LeafType.BOOLEAN);
    }
}
