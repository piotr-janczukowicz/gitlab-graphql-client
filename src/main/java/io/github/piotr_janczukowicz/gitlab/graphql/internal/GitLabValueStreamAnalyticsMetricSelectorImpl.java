package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamAnalyticsMetricSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamMetricLinkTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabValueStreamAnalyticsMetricSelectorImpl implements GitLabValueStreamAnalyticsMetricSelector {

    private final Cursor cursor;

    GitLabValueStreamAnalyticsMetricSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String identifier() {
        return cursor.requiredScalar("identifier", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> links(
            final Function<GitLabValueStreamMetricLinkTypeSelector, R> selection) {
        return cursor.requiredList(
                "links", child -> selection.apply(new GitLabValueStreamMetricLinkTypeSelectorImpl(child)));
    }

    @Override
    public String title() {
        return cursor.requiredScalar("title", LeafType.STRING);
    }

    @Override
    public @Nullable String unit() {
        return cursor.scalar("unit", LeafType.STRING);
    }

    @Override
    public @Nullable Double value() {
        return cursor.scalar("value", LeafType.FLOAT);
    }
}
