package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabClusterAgentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabClusterAgentUrlConfigurationSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabClusterAgentUrlConfigurationSelectorImpl implements GitLabClusterAgentUrlConfigurationSelector {

    private final Cursor cursor;

    GitLabClusterAgentUrlConfigurationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String caCert() {
        return cursor.scalar("caCert", LeafType.STRING);
    }

    @Override
    public @Nullable String clientCert() {
        return cursor.scalar("clientCert", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R clusterAgent(
            final Function<GitLabClusterAgentSelector, R> selection) {
        return cursor.object("clusterAgent", child -> selection.apply(new GitLabClusterAgentSelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String publicKey() {
        return cursor.scalar("publicKey", LeafType.STRING);
    }

    @Override
    public @Nullable String tlsHost() {
        return cursor.scalar("tlsHost", LeafType.STRING);
    }

    @Override
    public @Nullable String url() {
        return cursor.scalar("url", LeafType.STRING);
    }
}
