package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupAiAgentIdentitiesFilterBuilder {

    private List<GitLabAiExternalAgentType> agentTypes;
    private String userId;
    private GitLabAiAgentIdentityStatus status;

    private GitLabGroupAiAgentIdentitiesFilterBuilder() {}

    public static GitLabGroupAiAgentIdentitiesFilterBuilder builder() {
        return new GitLabGroupAiAgentIdentitiesFilterBuilder();
    }

    public static GitLabGroupAiAgentIdentitiesFilterBuilder builder(final GitLabGroupAiAgentIdentitiesFilter from) {
        return new GitLabGroupAiAgentIdentitiesFilterBuilder()
                .agentTypes(from.agentTypes())
                .userId(from.userId())
                .status(from.status());
    }

    public GitLabGroupAiAgentIdentitiesFilterBuilder agentTypes(final List<GitLabAiExternalAgentType> agentTypes) {
        this.agentTypes = agentTypes;
        return this;
    }

    public GitLabGroupAiAgentIdentitiesFilterBuilder userId(final String userId) {
        this.userId = userId;
        return this;
    }

    public GitLabGroupAiAgentIdentitiesFilterBuilder status(final GitLabAiAgentIdentityStatus status) {
        this.status = status;
        return this;
    }

    public GitLabGroupAiAgentIdentitiesFilter build() {
        return new GitLabGroupAiAgentIdentitiesFilter(agentTypes, userId, status);
    }
}
