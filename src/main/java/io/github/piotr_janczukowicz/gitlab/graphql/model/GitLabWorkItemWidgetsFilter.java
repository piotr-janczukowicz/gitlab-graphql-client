package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitLabWorkItemWidgetsFilter(
        @Nullable List<GitLabWorkItemWidgetType> exceptTypes,
        @Nullable List<GitLabWorkItemWidgetType> onlyTypes) {
    public GitLabWorkItemWidgetsFilter {
        exceptTypes = ListUtils.copy(exceptTypes);
        onlyTypes = ListUtils.copy(onlyTypes);
    }
}
