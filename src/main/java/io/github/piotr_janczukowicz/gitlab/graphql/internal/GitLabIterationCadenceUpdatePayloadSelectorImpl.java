package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIterationCadenceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIterationCadenceUpdatePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabIterationCadenceUpdatePayloadSelectorImpl implements GitLabIterationCadenceUpdatePayloadSelector {

    private final Cursor cursor;

    GitLabIterationCadenceUpdatePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R iterationCadence(
            final Function<GitLabIterationCadenceSelector, R> selection) {
        return cursor.object(
                "iterationCadence", child -> selection.apply(new GitLabIterationCadenceSelectorImpl(child)));
    }
}
