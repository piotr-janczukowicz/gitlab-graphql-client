package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiSelfHostedModelConnectionCheckPayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCloudConnectorProbeResultSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAiSelfHostedModelConnectionCheckPayloadSelectorImpl
        implements GitLabAiSelfHostedModelConnectionCheckPayloadSelector {

    private final Cursor cursor;

    GitLabAiSelfHostedModelConnectionCheckPayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R result(
            final Function<GitLabCloudConnectorProbeResultSelector, R> selection) {
        return cursor.object(
                "result", child -> selection.apply(new GitLabCloudConnectorProbeResultSelectorImpl(child)));
    }
}
