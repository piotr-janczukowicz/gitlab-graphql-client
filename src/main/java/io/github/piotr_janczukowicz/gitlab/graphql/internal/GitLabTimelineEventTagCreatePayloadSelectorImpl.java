package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimelineEventTagCreatePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimelineEventTagTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabTimelineEventTagCreatePayloadSelectorImpl implements GitLabTimelineEventTagCreatePayloadSelector {

    private final Cursor cursor;

    GitLabTimelineEventTagCreatePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R timelineEventTag(
            final Function<GitLabTimelineEventTagTypeSelector, R> selection) {
        return cursor.object(
                "timelineEventTag", child -> selection.apply(new GitLabTimelineEventTagTypeSelectorImpl(child)));
    }
}
