package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAgentPlatformMetricsNotInput(@Nullable List<String> flowTypes) {
    public GitLabAgentPlatformMetricsNotInput {
        flowTypes = ListUtils.copy(flowTypes);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder().value("flowTypes", flowTypes).build();
    }
}
