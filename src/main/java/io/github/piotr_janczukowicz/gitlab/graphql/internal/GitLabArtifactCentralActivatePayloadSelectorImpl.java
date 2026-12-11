package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralActivatePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabArtifactCentralActivatePayloadSelectorImpl implements GitLabArtifactCentralActivatePayloadSelector {

    private final Cursor cursor;

    GitLabArtifactCentralActivatePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R registry(
            final Function<GitLabArtifactCentralSelector, R> selection) {
        return cursor.object("registry", child -> selection.apply(new GitLabArtifactCentralSelectorImpl(child)));
    }
}
