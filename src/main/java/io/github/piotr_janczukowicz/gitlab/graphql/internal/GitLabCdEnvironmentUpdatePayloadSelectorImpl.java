package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdEnvironmentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdEnvironmentUpdatePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCdEnvironmentUpdatePayloadSelectorImpl implements GitLabCdEnvironmentUpdatePayloadSelector {

    private final Cursor cursor;

    GitLabCdEnvironmentUpdatePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R environment(
            final Function<GitLabCdEnvironmentSelector, R> selection) {
        return cursor.object("environment", child -> selection.apply(new GitLabCdEnvironmentSelectorImpl(child)));
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
