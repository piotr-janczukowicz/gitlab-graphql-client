package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceBanDestroyPayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceBanSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabNamespaceBanDestroyPayloadSelectorImpl implements GitLabNamespaceBanDestroyPayloadSelector {

    private final Cursor cursor;

    GitLabNamespaceBanDestroyPayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R namespaceBan(
            final Function<GitLabNamespaceBanSelector, R> selection) {
        return cursor.object("namespaceBan", child -> selection.apply(new GitLabNamespaceBanSelectorImpl(child)));
    }
}
