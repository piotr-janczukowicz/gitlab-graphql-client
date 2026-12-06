package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabCustomizableDashboardPanelSelector {

    @Nullable GitLabJson gridAttributes();

    @Nullable GitLabJson queryOverrides();

    @Nullable String title();

    @Nullable String titleIcon();

    <R extends @Nullable Object> @Nullable R tooltip(
            Function<GitLabCustomizableDashboardPanelTooltipSelector, R> selection);

    <R extends @Nullable Object> List<R> views(Function<GitLabCustomizableDashboardPanelViewSelector, R> selection);

    <R extends @Nullable Object> @Nullable R visualization(
            Function<GitLabCustomizableDashboardVisualizationSelector, R> selection);
}
