package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositoryStatisticsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.math.BigInteger;
import org.jspecify.annotations.Nullable;

final class GitLabArtifactCentralRepositoryStatisticsSelectorImpl
        implements GitLabArtifactCentralRepositoryStatisticsSelector {

    private final Cursor cursor;

    GitLabArtifactCentralRepositoryStatisticsSelectorImpl(final Cursor cursor) {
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
