package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicDescendantWeightsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.math.BigInteger;
import org.jspecify.annotations.Nullable;

final class GitLabEpicDescendantWeightsSelectorImpl implements GitLabEpicDescendantWeightsSelector {

    private final Cursor cursor;

    GitLabEpicDescendantWeightsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Deprecated(since = "16.6")
    @Override
    public @Nullable Integer closedIssues() {
        return cursor.scalar("closedIssues", LeafType.INT);
    }

    @Override
    public @Nullable BigInteger closedIssuesTotal() {
        return cursor.scalar("closedIssuesTotal", LeafType.BIG_INTEGER);
    }

    @Deprecated(since = "16.6")
    @Override
    public @Nullable Integer openedIssues() {
        return cursor.scalar("openedIssues", LeafType.INT);
    }

    @Override
    public @Nullable BigInteger openedIssuesTotal() {
        return cursor.scalar("openedIssuesTotal", LeafType.BIG_INTEGER);
    }
}
