package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceClusterAgentMappingSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;

final class GitLabNamespaceClusterAgentMappingSelectorImpl implements GitLabNamespaceClusterAgentMappingSelector {

    private final Cursor cursor;

    GitLabNamespaceClusterAgentMappingSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String clusterAgentId() {
        return cursor.requiredScalar("clusterAgentId", LeafType.STRING);
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public String creatorId() {
        return cursor.requiredScalar("creatorId", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String namespaceId() {
        return cursor.requiredScalar("namespaceId", LeafType.STRING);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }
}
