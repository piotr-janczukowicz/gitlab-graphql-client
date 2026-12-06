package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLifecycleCreatePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemLifecycleSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabLifecycleCreatePayloadSelectorImpl implements GitLabLifecycleCreatePayloadSelector {

    private final Cursor cursor;

    GitLabLifecycleCreatePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R lifecycle(
            final Function<GitLabWorkItemLifecycleSelector, R> selection) {
        return cursor.object("lifecycle", child -> selection.apply(new GitLabWorkItemLifecycleSelectorImpl(child)));
    }
}
