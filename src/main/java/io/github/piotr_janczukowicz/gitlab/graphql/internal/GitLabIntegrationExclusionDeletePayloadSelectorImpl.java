package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIntegrationExclusionDeletePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIntegrationExclusionSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabIntegrationExclusionDeletePayloadSelectorImpl
        implements GitLabIntegrationExclusionDeletePayloadSelector {

    private final Cursor cursor;

    GitLabIntegrationExclusionDeletePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> List<R> exclusions(
            final Function<GitLabIntegrationExclusionSelector, R> selection) {
        return cursor.list("exclusions", child -> selection.apply(new GitLabIntegrationExclusionSelectorImpl(child)));
    }
}
