package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRepositoryStatisticsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.math.BigInteger;
import org.jspecify.annotations.Nullable;

final class GitLabArtifactRegistryRepositoryStatisticsSelectorImpl
        implements GitLabArtifactRegistryRepositoryStatisticsSelector {

    private final Cursor cursor;

    GitLabArtifactRegistryRepositoryStatisticsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable BigInteger imagesCount() {
        return cursor.scalar("imagesCount", LeafType.BIG_INTEGER);
    }

    @Override
    public @Nullable BigInteger packagesCount() {
        return cursor.scalar("packagesCount", LeafType.BIG_INTEGER);
    }
}
