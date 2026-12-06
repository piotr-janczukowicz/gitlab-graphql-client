package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiDedicatedHostedRunnerUsageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceUnionSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.LocalDate;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCiDedicatedHostedRunnerUsageSelectorImpl implements GitLabCiDedicatedHostedRunnerUsageSelector {

    private final Cursor cursor;

    GitLabCiDedicatedHostedRunnerUsageSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String billingMonth() {
        return cursor.requiredScalar("billingMonth", LeafType.STRING);
    }

    @Override
    public LocalDate billingMonthIso8601() {
        return cursor.requiredScalar("billingMonthIso8601", LeafType.LOCAL_DATE);
    }

    @Override
    public int computeMinutes() {
        return cursor.requiredScalar("computeMinutes", LeafType.INT);
    }

    @Override
    public double computeMinutesUsage() {
        return cursor.requiredScalar("computeMinutesUsage", LeafType.FLOAT);
    }

    @Override
    public double durationMinutes() {
        return cursor.requiredScalar("durationMinutes", LeafType.FLOAT);
    }

    @Override
    public int durationSeconds() {
        return cursor.requiredScalar("durationSeconds", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R rootNamespace(
            final Function<GitLabNamespaceUnionSelector, R> selection) {
        return cursor.object("rootNamespace", child -> selection.apply(new GitLabNamespaceUnionSelectorImpl(child)));
    }
}
