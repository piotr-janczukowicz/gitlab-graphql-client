package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUpdateDuoWorkflowToolCallApprovalsPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabUpdateDuoWorkflowToolCallApprovalsPayloadSelectorImpl
        implements GitLabUpdateDuoWorkflowToolCallApprovalsPayloadSelector {

    private final Cursor cursor;

    GitLabUpdateDuoWorkflowToolCallApprovalsPayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R workflow(final Function<GitLabDuoWorkflowSelector, R> selection) {
        return cursor.object("workflow", child -> selection.apply(new GitLabDuoWorkflowSelectorImpl(child)));
    }
}
