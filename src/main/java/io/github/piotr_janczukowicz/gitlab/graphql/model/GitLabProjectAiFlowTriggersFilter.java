package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabProjectAiFlowTriggersFilter(
        @Nullable List<String> ids,
        @Experimental @Nullable GitLabAiFlowTriggerKind kind,
        @Experimental @Nullable Boolean active,
        @Experimental @Nullable GitLabAiFlowTriggerEventType eventType,
        @Experimental @Nullable String search,
        @Experimental @Nullable GitLabAiFlowTriggerLastRunStatus lastRunStatus,
        @Experimental @Nullable GitLabAiFlowTriggerSort sort) {
    public GitLabProjectAiFlowTriggersFilter {
        ids = ListUtils.copy(ids);
    }
}
