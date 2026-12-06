package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceClusterAgentMappingSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceCreateRemoteDevelopmentClusterAgentMappingPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabNamespaceCreateRemoteDevelopmentClusterAgentMappingPayloadSelectorImpl
        implements GitLabNamespaceCreateRemoteDevelopmentClusterAgentMappingPayloadSelector {

    private final Cursor cursor;

    GitLabNamespaceCreateRemoteDevelopmentClusterAgentMappingPayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R namespaceClusterAgentMapping(
            final Function<GitLabNamespaceClusterAgentMappingSelector, R> selection) {
        return cursor.object(
                "namespaceClusterAgentMapping",
                child -> selection.apply(new GitLabNamespaceClusterAgentMappingSelectorImpl(child)));
    }
}
