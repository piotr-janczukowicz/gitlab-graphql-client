package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryVersionStatisticsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.math.BigInteger;
import org.jspecify.annotations.Nullable;

final class GitLabArtifactRegistryVersionStatisticsSelectorImpl
        implements GitLabArtifactRegistryVersionStatisticsSelector {

    private final Cursor cursor;

    GitLabArtifactRegistryVersionStatisticsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable BigInteger filesCount() {
        return cursor.scalar("filesCount", LeafType.BIG_INTEGER);
    }
}
