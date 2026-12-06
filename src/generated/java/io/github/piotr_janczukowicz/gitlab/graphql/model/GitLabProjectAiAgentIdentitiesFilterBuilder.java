package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectAiAgentIdentitiesFilterBuilder {

    private List<GitLabAiExternalAgentType> agentTypes;
    private String userId;
    private GitLabAiAgentIdentityStatus status;

    private GitLabProjectAiAgentIdentitiesFilterBuilder() {}

    public static GitLabProjectAiAgentIdentitiesFilterBuilder builder() {
        return new GitLabProjectAiAgentIdentitiesFilterBuilder();
    }

    public static GitLabProjectAiAgentIdentitiesFilterBuilder builder(final GitLabProjectAiAgentIdentitiesFilter from) {
        return new GitLabProjectAiAgentIdentitiesFilterBuilder()
                .agentTypes(from.agentTypes())
                .userId(from.userId())
                .status(from.status());
    }

    public GitLabProjectAiAgentIdentitiesFilterBuilder agentTypes(final List<GitLabAiExternalAgentType> agentTypes) {
        this.agentTypes = agentTypes;
        return this;
    }

    public GitLabProjectAiAgentIdentitiesFilterBuilder userId(final String userId) {
        this.userId = userId;
        return this;
    }

    public GitLabProjectAiAgentIdentitiesFilterBuilder status(final GitLabAiAgentIdentityStatus status) {
        this.status = status;
        return this;
    }

    public GitLabProjectAiAgentIdentitiesFilter build() {
        return new GitLabProjectAiAgentIdentitiesFilter(agentTypes, userId, status);
    }
}
