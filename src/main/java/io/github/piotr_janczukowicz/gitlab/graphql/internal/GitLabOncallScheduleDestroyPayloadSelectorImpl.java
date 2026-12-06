package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIncidentManagementOncallScheduleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOncallScheduleDestroyPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabOncallScheduleDestroyPayloadSelectorImpl implements GitLabOncallScheduleDestroyPayloadSelector {

    private final Cursor cursor;

    GitLabOncallScheduleDestroyPayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R oncallSchedule(
            final Function<GitLabIncidentManagementOncallScheduleSelector, R> selection) {
        return cursor.object(
                "oncallSchedule",
                child -> selection.apply(new GitLabIncidentManagementOncallScheduleSelectorImpl(child)));
    }
}
