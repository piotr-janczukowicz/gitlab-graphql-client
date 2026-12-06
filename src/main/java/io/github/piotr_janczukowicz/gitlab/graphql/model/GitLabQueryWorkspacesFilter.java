package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitLabQueryWorkspacesFilter(
        @Nullable List<String> ids,
        @Nullable List<String> projectIds,
        @Nullable List<String> actualStates,
        @Nullable List<String> userIds,
        @Nullable List<String> agentIds,
        @Deprecated(since = "16.7") @Nullable List<String> includeActualStates) {
    public GitLabQueryWorkspacesFilter {
        ids = ListUtils.copy(ids);
        projectIds = ListUtils.copy(projectIds);
        actualStates = ListUtils.copy(actualStates);
        userIds = ListUtils.copy(userIds);
        agentIds = ListUtils.copy(agentIds);
        includeActualStates = ListUtils.copy(includeActualStates);
    }
}
