package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabClusterAgentUrlConfigurationCreatePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabClusterAgentUrlConfigurationSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabClusterAgentUrlConfigurationCreatePayloadSelectorImpl
        implements GitLabClusterAgentUrlConfigurationCreatePayloadSelector {

    private final Cursor cursor;

    GitLabClusterAgentUrlConfigurationCreatePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R urlConfiguration(
            final Function<GitLabClusterAgentUrlConfigurationSelector, R> selection) {
        return cursor.object(
                "urlConfiguration",
                child -> selection.apply(new GitLabClusterAgentUrlConfigurationSelectorImpl(child)));
    }
}
