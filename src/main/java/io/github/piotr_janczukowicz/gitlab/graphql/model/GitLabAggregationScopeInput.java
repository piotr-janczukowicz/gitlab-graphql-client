package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAggregationScopeInput(
        @Nullable List<String> groupFullPaths,
        @Nullable List<String> projectFullPaths,
        @Experimental @Nullable List<String> workforceUnitIds) {
    public GitLabAggregationScopeInput {
        groupFullPaths = ListUtils.copy(groupFullPaths);
        projectFullPaths = ListUtils.copy(projectFullPaths);
        workforceUnitIds = ListUtils.copy(workforceUnitIds);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("groupFullPaths", groupFullPaths)
                .value("projectFullPaths", projectFullPaths)
                .value("workforceUnitIds", workforceUnitIds)
                .build();
    }
}
