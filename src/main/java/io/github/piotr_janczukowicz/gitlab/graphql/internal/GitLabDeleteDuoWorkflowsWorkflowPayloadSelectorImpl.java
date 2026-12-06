package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeleteDuoWorkflowsWorkflowPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabDeleteDuoWorkflowsWorkflowPayloadSelectorImpl
        implements GitLabDeleteDuoWorkflowsWorkflowPayloadSelector {

    private final Cursor cursor;

    GitLabDeleteDuoWorkflowsWorkflowPayloadSelectorImpl(final Cursor cursor) {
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
    public boolean success() {
        return cursor.requiredScalar("success", LeafType.BOOLEAN);
    }
}
