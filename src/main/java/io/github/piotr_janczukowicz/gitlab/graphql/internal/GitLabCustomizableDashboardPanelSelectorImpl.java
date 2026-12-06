package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomizableDashboardPanelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomizableDashboardPanelTooltipSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomizableDashboardPanelViewSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomizableDashboardVisualizationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCustomizableDashboardPanelSelectorImpl implements GitLabCustomizableDashboardPanelSelector {

    private final Cursor cursor;

    GitLabCustomizableDashboardPanelSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable GitLabJson gridAttributes() {
        return cursor.scalar("gridAttributes", LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")));
    }

    @Override
    public @Nullable GitLabJson queryOverrides() {
        return cursor.scalar("queryOverrides", LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")));
    }

    @Override
    public @Nullable String title() {
        return cursor.scalar("title", LeafType.STRING);
    }

    @Override
    public @Nullable String titleIcon() {
        return cursor.scalar("titleIcon", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R tooltip(
            final Function<GitLabCustomizableDashboardPanelTooltipSelector, R> selection) {
        return cursor.object(
                "tooltip", child -> selection.apply(new GitLabCustomizableDashboardPanelTooltipSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> views(
            final Function<GitLabCustomizableDashboardPanelViewSelector, R> selection) {
        return cursor.requiredList(
                "views", child -> selection.apply(new GitLabCustomizableDashboardPanelViewSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R visualization(
            final Function<GitLabCustomizableDashboardVisualizationSelector, R> selection) {
        return cursor.object(
                "visualization",
                child -> selection.apply(new GitLabCustomizableDashboardVisualizationSelectorImpl(child)));
    }
}
