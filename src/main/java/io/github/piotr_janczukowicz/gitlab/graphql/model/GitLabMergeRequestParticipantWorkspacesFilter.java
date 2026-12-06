package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitLabMergeRequestParticipantWorkspacesFilter(
        @Nullable List<String> ids,
        @Nullable List<String> projectIds,
        @Nullable List<String> actualStates,
        @Nullable List<String> agentIds,
        @Deprecated(since = "16.7") @Nullable List<String> includeActualStates) {
    public GitLabMergeRequestParticipantWorkspacesFilter {
        ids = ListUtils.copy(ids);
        projectIds = ListUtils.copy(projectIds);
        actualStates = ListUtils.copy(actualStates);
        agentIds = ListUtils.copy(agentIds);
        includeActualStates = ListUtils.copy(includeActualStates);
    }
}
