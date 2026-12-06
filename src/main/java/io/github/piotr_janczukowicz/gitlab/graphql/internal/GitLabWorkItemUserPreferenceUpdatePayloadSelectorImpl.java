package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemTypesUserPreferenceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemUserPreferenceUpdatePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemUserPreferenceUpdatePayloadSelectorImpl
        implements GitLabWorkItemUserPreferenceUpdatePayloadSelector {

    private final Cursor cursor;

    GitLabWorkItemUserPreferenceUpdatePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R userPreferences(
            final Function<GitLabWorkItemTypesUserPreferenceSelector, R> selection) {
        return cursor.object(
                "userPreferences", child -> selection.apply(new GitLabWorkItemTypesUserPreferenceSelectorImpl(child)));
    }
}
