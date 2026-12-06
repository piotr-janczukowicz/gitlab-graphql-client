package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestRiskContributingSignalSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabMergeRequestRiskContributingSignalSelectorImpl
        implements GitLabMergeRequestRiskContributingSignalSelector {

    private final Cursor cursor;

    GitLabMergeRequestRiskContributingSignalSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public double contribution() {
        return cursor.requiredScalar("contribution", LeafType.FLOAT);
    }

    @Override
    public @Nullable String detail() {
        return cursor.scalar("detail", LeafType.STRING);
    }

    @Override
    public @Nullable String label() {
        return cursor.scalar("label", LeafType.STRING);
    }

    @Override
    public String signal() {
        return cursor.requiredScalar("signal", LeafType.STRING);
    }
}
