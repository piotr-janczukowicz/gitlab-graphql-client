package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCodeSuggestionMetricsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabCodeSuggestionMetricsSelectorImpl implements GitLabCodeSuggestionMetricsSelector {

    private final Cursor cursor;

    GitLabCodeSuggestionMetricsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer acceptedCount() {
        return cursor.scalar("acceptedCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer acceptedLinesOfCode() {
        return cursor.scalar("acceptedLinesOfCode", LeafType.INT);
    }

    @Override
    public @Nullable Integer contributorsCount() {
        return cursor.scalar("contributorsCount", LeafType.INT);
    }

    @Override
    public List<String> ideNames() {
        return cursor.scalarList("ideNames", LeafType.STRING);
    }

    @Override
    public List<String> languages() {
        return cursor.scalarList("languages", LeafType.STRING);
    }

    @Override
    public @Nullable Integer shownCount() {
        return cursor.scalar("shownCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer shownLinesOfCode() {
        return cursor.scalar("shownLinesOfCode", LeafType.INT);
    }
}
