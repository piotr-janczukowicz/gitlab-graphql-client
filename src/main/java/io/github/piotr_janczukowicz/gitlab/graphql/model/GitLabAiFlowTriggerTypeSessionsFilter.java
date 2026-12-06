package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAiFlowTriggerTypeSessionsFilter(
        @Experimental @Nullable List<GitLabDuoWorkflowStatus> statuses,
        @Experimental @Nullable String search,
        @Experimental @Nullable Instant createdAfter,
        @Experimental @Nullable Instant createdBefore,
        @Experimental @Nullable GitLabDuoWorkflowsWorkflowSort sort) {
    public GitLabAiFlowTriggerTypeSessionsFilter {
        statuses = ListUtils.copy(statuses);
    }
}
