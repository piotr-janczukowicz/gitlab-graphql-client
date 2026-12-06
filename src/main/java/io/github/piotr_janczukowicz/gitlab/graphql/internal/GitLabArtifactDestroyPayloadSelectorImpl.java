package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactDestroyPayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobArtifactSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabArtifactDestroyPayloadSelectorImpl implements GitLabArtifactDestroyPayloadSelector {

    private final Cursor cursor;

    GitLabArtifactDestroyPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R artifact(final Function<GitLabCiJobArtifactSelector, R> selection) {
        return cursor.object("artifact", child -> selection.apply(new GitLabCiJobArtifactSelectorImpl(child)));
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
