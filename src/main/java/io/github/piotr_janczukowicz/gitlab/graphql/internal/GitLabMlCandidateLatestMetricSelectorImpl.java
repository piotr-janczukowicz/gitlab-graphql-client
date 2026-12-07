package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlCandidateLatestMetricHistoryFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlCandidateLatestMetricHistoryFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlCandidateLatestMetricSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMlCandidateMetricSelector;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabMlCandidateLatestMetricSelectorImpl implements GitLabMlCandidateLatestMetricSelector {

    private final Cursor cursor;

    GitLabMlCandidateLatestMetricSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> history(
            final GitLabMlCandidateLatestMetricHistoryFilter filter,
            final Function<GitLabMlCandidateMetricSelector, R> selection) {
        requireNonNull(filter, "filter");
        return cursor.requiredList(
                "history",
                child -> selection.apply(new GitLabMlCandidateMetricSelectorImpl(child)),
                Argument.of("first", "Int", filter.first()));
    }

    @Override
    public <R extends @Nullable Object> List<R> history(final Function<GitLabMlCandidateMetricSelector, R> selection) {
        return history(
                GitLabMlCandidateLatestMetricHistoryFilterBuilder.builder().build(), selection);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public int step() {
        return cursor.requiredScalar("step", LeafType.INT);
    }

    @Override
    public double value() {
        return cursor.requiredScalar("value", LeafType.FLOAT);
    }
}
