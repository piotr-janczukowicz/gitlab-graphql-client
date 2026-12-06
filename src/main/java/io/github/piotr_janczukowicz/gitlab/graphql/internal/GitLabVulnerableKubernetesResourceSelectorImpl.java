package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabClusterAgentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerableKubernetesResourceSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabVulnerableKubernetesResourceSelectorImpl implements GitLabVulnerableKubernetesResourceSelector {

    private final Cursor cursor;

    GitLabVulnerableKubernetesResourceSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R agent(final Function<GitLabClusterAgentSelector, R> selection) {
        return cursor.object("agent", child -> selection.apply(new GitLabClusterAgentSelectorImpl(child)));
    }

    @Override
    public @Nullable String clusterId() {
        return cursor.scalar("clusterId", LeafType.STRING);
    }

    @Override
    public String containerName() {
        return cursor.requiredScalar("containerName", LeafType.STRING);
    }

    @Override
    public String kind() {
        return cursor.requiredScalar("kind", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public String namespace() {
        return cursor.requiredScalar("namespace", LeafType.STRING);
    }
}
