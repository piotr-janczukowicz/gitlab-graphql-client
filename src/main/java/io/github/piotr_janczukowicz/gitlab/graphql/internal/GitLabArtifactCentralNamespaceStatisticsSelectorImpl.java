package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralNamespaceStatisticsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.math.BigInteger;
import org.jspecify.annotations.Nullable;

final class GitLabArtifactCentralNamespaceStatisticsSelectorImpl
        implements GitLabArtifactCentralNamespaceStatisticsSelector {

    private final Cursor cursor;

    GitLabArtifactCentralNamespaceStatisticsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable BigInteger deduplicatedSizeBytes() {
        return cursor.scalar("deduplicatedSizeBytes", LeafType.BIG_INTEGER);
    }

    @Override
    public @Nullable BigInteger repositoriesCount() {
        return cursor.scalar("repositoriesCount", LeafType.BIG_INTEGER);
    }
}
