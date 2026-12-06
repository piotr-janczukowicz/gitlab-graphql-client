package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSecurityTrainingSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityTrainingUpdatePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSecurityTrainingUpdatePayloadSelectorImpl implements GitLabSecurityTrainingUpdatePayloadSelector {

    private final Cursor cursor;

    GitLabSecurityTrainingUpdatePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R training(
            final Function<GitLabProjectSecurityTrainingSelector, R> selection) {
        return cursor.object(
                "training", child -> selection.apply(new GitLabProjectSecurityTrainingSelectorImpl(child)));
    }
}
