package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRunnerBulkPausePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabRunnerBulkPausePayloadSelectorImpl implements GitLabRunnerBulkPausePayloadSelector {

    private final Cursor cursor;

    GitLabRunnerBulkPausePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }

    @Override
    public @Nullable Integer updatedCount() {
        return cursor.scalar("updatedCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> List<R> updatedRunners(final Function<GitLabCiRunnerSelector, R> selection) {
        return cursor.list("updatedRunners", child -> selection.apply(new GitLabCiRunnerSelectorImpl(child)));
    }
}
