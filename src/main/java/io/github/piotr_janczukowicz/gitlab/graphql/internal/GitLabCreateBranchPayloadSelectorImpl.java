package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBranchSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCreateBranchPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCreateBranchPayloadSelectorImpl implements GitLabCreateBranchPayloadSelector {

    private final Cursor cursor;

    GitLabCreateBranchPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R branch(final Function<GitLabBranchSelector, R> selection) {
        return cursor.object("branch", child -> selection.apply(new GitLabBranchSelectorImpl(child)));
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
