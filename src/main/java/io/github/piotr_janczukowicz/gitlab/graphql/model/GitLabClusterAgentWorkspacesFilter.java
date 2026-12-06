package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitLabClusterAgentWorkspacesFilter(
        @Nullable List<String> ids,
        @Nullable List<String> projectIds,
        @Nullable List<String> actualStates) {
    public GitLabClusterAgentWorkspacesFilter {
        ids = ListUtils.copy(ids);
        projectIds = ListUtils.copy(projectIds);
        actualStates = ListUtils.copy(actualStates);
    }
}
