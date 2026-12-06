package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineScheduleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineScheduleTakeOwnershipPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabPipelineScheduleTakeOwnershipPayloadSelectorImpl
        implements GitLabPipelineScheduleTakeOwnershipPayloadSelector {

    private final Cursor cursor;

    GitLabPipelineScheduleTakeOwnershipPayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R pipelineSchedule(
            final Function<GitLabPipelineScheduleSelector, R> selection) {
        return cursor.object(
                "pipelineSchedule", child -> selection.apply(new GitLabPipelineScheduleSelectorImpl(child)));
    }
}
