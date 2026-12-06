package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkspaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkspaceUpdatePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWorkspaceUpdatePayloadSelectorImpl implements GitLabWorkspaceUpdatePayloadSelector {

    private final Cursor cursor;

    GitLabWorkspaceUpdatePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R workspace(final Function<GitLabWorkspaceSelector, R> selection) {
        return cursor.object("workspace", child -> selection.apply(new GitLabWorkspaceSelectorImpl(child)));
    }
}
