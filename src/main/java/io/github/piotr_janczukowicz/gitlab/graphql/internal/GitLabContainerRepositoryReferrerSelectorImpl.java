package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositoryReferrerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositoryTagPermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabContainerRepositoryReferrerSelectorImpl implements GitLabContainerRepositoryReferrerSelector {

    private final Cursor cursor;

    GitLabContainerRepositoryReferrerSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String artifactType() {
        return cursor.scalar("artifactType", LeafType.STRING);
    }

    @Override
    public @Nullable String digest() {
        return cursor.scalar("digest", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R userPermissions(
            final Function<GitLabContainerRepositoryTagPermissionsSelector, R> selection) {
        return cursor.requiredObject(
                "userPermissions",
                child -> selection.apply(new GitLabContainerRepositoryTagPermissionsSelectorImpl(child)));
    }
}
