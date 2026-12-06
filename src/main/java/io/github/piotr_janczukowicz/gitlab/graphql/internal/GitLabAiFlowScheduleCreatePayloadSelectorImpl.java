package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowScheduleCreatePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowScheduleTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiFlowScheduleCreatePayloadSelectorImpl implements GitLabAiFlowScheduleCreatePayloadSelector {

    private final Cursor cursor;

    GitLabAiFlowScheduleCreatePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R aiFlowSchedule(
            final Function<GitLabAiFlowScheduleTypeSelector, R> selection) {
        return cursor.object(
                "aiFlowSchedule", child -> selection.apply(new GitLabAiFlowScheduleTypeSelectorImpl(child)));
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
