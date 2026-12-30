package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabGroupDuoWorkflowWorkflowsFilter(
        @Nullable String projectPath,
        @Nullable String projectId,
        @Experimental @Nullable String namespaceId,
        @Nullable String mergeRequestIid,
        @Nullable String type,
        @Nullable List<String> excludeTypes,
        @Experimental @Nullable List<GitLabDuoWorkflowSourceType> excludeSourceTypes,
        @Experimental @Nullable Boolean excludeCreatedInteractiveCliSessions,
        @Nullable GitLabDuoWorkflowsWorkflowSort sort,
        @Nullable GitLabWorkflowEnvironment environment,
        @Nullable String workflowId,
        @Nullable List<String> ids,
        @Nullable String search,
        @Nullable GitLabDuoWorkflowStatusGroup statusGroup,
        @Nullable List<GitLabDuoWorkflowStatus> statuses,
        @Nullable Instant updatedAfter,
        @Nullable String workItemIid) {
    public GitLabGroupDuoWorkflowWorkflowsFilter {
        excludeTypes = ListUtils.copy(excludeTypes);
        excludeSourceTypes = ListUtils.copy(excludeSourceTypes);
        ids = ListUtils.copy(ids);
        statuses = ListUtils.copy(statuses);
    }
}
