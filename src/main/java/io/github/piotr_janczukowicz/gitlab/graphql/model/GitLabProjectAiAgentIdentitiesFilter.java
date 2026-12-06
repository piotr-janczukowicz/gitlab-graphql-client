package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabProjectAiAgentIdentitiesFilter(
        @Nullable List<GitLabAiExternalAgentType> agentTypes,
        @Nullable String userId,
        @Nullable GitLabAiAgentIdentityStatus status) {
    public GitLabProjectAiAgentIdentitiesFilter {
        agentTypes = ListUtils.copy(agentTypes);
    }
}
