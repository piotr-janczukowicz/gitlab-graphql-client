package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabCustomizableDashboardPanelViewSelector {

    @Nullable String text();

    <R extends @Nullable Object> @Nullable R visualization(
            Function<GitLabCustomizableDashboardVisualizationSelector, R> selection);
}
