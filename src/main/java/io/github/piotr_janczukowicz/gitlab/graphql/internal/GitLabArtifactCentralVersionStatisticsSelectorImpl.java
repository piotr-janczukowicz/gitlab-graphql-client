package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralVersionStatisticsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.math.BigInteger;
import org.jspecify.annotations.Nullable;

final class GitLabArtifactCentralVersionStatisticsSelectorImpl
        implements GitLabArtifactCentralVersionStatisticsSelector {

    private final Cursor cursor;

    GitLabArtifactCentralVersionStatisticsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable BigInteger filesCount() {
        return cursor.scalar("filesCount", LeafType.BIG_INTEGER);
    }
}
