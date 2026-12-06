package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositorySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDestroyContainerRepositoryPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDestroyContainerRepositoryPayloadSelectorImpl
        implements GitLabDestroyContainerRepositoryPayloadSelector {

    private final Cursor cursor;

    GitLabDestroyContainerRepositoryPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R containerRepository(
            final Function<GitLabContainerRepositorySelector, R> selection) {
        return cursor.requiredObject(
                "containerRepository", child -> selection.apply(new GitLabContainerRepositorySelectorImpl(child)));
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
