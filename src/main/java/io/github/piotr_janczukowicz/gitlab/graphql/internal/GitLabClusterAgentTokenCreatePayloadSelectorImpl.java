package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabClusterAgentTokenCreatePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabClusterAgentTokenSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabClusterAgentTokenCreatePayloadSelectorImpl implements GitLabClusterAgentTokenCreatePayloadSelector {

    private final Cursor cursor;

    GitLabClusterAgentTokenCreatePayloadSelectorImpl(final Cursor cursor) {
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
    public @Nullable String secret() {
        return cursor.scalar("secret", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R token(
            final Function<GitLabClusterAgentTokenSelector, R> selection) {
        return cursor.object("token", child -> selection.apply(new GitLabClusterAgentTokenSelectorImpl(child)));
    }
}
