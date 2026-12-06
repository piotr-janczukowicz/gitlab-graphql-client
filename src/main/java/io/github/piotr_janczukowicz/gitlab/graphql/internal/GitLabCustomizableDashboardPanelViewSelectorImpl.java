package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomizableDashboardPanelViewSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomizableDashboardVisualizationSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCustomizableDashboardPanelViewSelectorImpl implements GitLabCustomizableDashboardPanelViewSelector {

    private final Cursor cursor;

    GitLabCustomizableDashboardPanelViewSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String text() {
        return cursor.scalar("text", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R visualization(
            final Function<GitLabCustomizableDashboardVisualizationSelector, R> selection) {
        return cursor.object(
                "visualization",
                child -> selection.apply(new GitLabCustomizableDashboardVisualizationSelectorImpl(child)));
    }
}
