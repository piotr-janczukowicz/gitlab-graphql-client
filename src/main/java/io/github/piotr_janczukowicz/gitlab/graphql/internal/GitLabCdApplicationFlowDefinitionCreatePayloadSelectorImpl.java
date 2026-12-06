package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationFlowDefinitionCreatePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationFlowDefinitionSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCdApplicationFlowDefinitionCreatePayloadSelectorImpl
        implements GitLabCdApplicationFlowDefinitionCreatePayloadSelector {

    private final Cursor cursor;

    GitLabCdApplicationFlowDefinitionCreatePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R applicationFlowDefinition(
            final Function<GitLabCdApplicationFlowDefinitionSelector, R> selection) {
        return cursor.object(
                "applicationFlowDefinition",
                child -> selection.apply(new GitLabCdApplicationFlowDefinitionSelectorImpl(child)));
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
