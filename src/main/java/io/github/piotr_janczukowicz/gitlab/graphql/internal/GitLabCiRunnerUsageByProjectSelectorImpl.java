package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerUsageByProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.math.BigInteger;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCiRunnerUsageByProjectSelectorImpl implements GitLabCiRunnerUsageByProjectSelector {

    private final Cursor cursor;

    GitLabCiRunnerUsageByProjectSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public BigInteger ciBuildCount() {
        return cursor.requiredScalar("ciBuildCount", LeafType.BIG_INTEGER);
    }

    @Override
    public BigInteger ciDuration() {
        return cursor.requiredScalar("ciDuration", LeafType.BIG_INTEGER);
    }

    @Deprecated(since = "17.5")
    @Override
    public BigInteger ciMinutesUsed() {
        return cursor.requiredScalar("ciMinutesUsed", LeafType.BIG_INTEGER);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.object("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }
}
