package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralStartTrialPayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralTrialSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabArtifactCentralStartTrialPayloadSelectorImpl
        implements GitLabArtifactCentralStartTrialPayloadSelector {

    private final Cursor cursor;

    GitLabArtifactCentralStartTrialPayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R trial(
            final Function<GitLabArtifactCentralTrialSelector, R> selection) {
        return cursor.object("trial", child -> selection.apply(new GitLabArtifactCentralTrialSelectorImpl(child)));
    }
}
