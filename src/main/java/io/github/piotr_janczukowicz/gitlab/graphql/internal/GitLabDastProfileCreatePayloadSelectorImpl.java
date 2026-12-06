package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastProfileCreatePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastProfileSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDastProfileCreatePayloadSelectorImpl implements GitLabDastProfileCreatePayloadSelector {

    private final Cursor cursor;

    GitLabDastProfileCreatePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R dastProfile(
            final Function<GitLabDastProfileSelector, R> selection) {
        return cursor.object("dastProfile", child -> selection.apply(new GitLabDastProfileSelectorImpl(child)));
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }

    @Override
    public @Nullable String pipelineUrl() {
        return cursor.scalar("pipelineUrl", LeafType.STRING);
    }
}
