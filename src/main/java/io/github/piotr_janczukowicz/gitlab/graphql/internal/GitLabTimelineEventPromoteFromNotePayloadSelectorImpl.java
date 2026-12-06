package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimelineEventPromoteFromNotePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimelineEventTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabTimelineEventPromoteFromNotePayloadSelectorImpl
        implements GitLabTimelineEventPromoteFromNotePayloadSelector {

    private final Cursor cursor;

    GitLabTimelineEventPromoteFromNotePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R timelineEvent(
            final Function<GitLabTimelineEventTypeSelector, R> selection) {
        return cursor.object("timelineEvent", child -> selection.apply(new GitLabTimelineEventTypeSelectorImpl(child)));
    }
}
