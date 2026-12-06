package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGoogleCloudArtifactRegistryArtifactSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabGoogleCloudArtifactRegistryArtifactSelectorImpl
        implements GitLabGoogleCloudArtifactRegistryArtifactSelector {

    private final Cursor cursor;

    GitLabGoogleCloudArtifactRegistryArtifactSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <S, R extends @Nullable Object> @Nullable R on(final Class<S> type, final Function<S, R> selection) {
        return Selectors.BRANCHES.on(cursor, GitLabGoogleCloudArtifactRegistryArtifactSelector.class, type, selection);
    }
}
