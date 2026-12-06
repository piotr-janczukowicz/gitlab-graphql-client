package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabCustomizableDashboardPanelTooltipSelector {

    String description();

    @Nullable String descriptionLink();
}
