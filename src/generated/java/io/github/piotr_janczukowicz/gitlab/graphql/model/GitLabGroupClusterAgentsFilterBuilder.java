package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupClusterAgentsFilterBuilder {

    private Boolean hasVulnerabilities;
    private Boolean hasRemoteDevelopmentAgentConfig;
    private Boolean hasWorkspacesAgentConfig;
    private Boolean hasRemoteDevelopmentEnabled;

    private GitLabGroupClusterAgentsFilterBuilder() {}

    public static GitLabGroupClusterAgentsFilterBuilder builder() {
        return new GitLabGroupClusterAgentsFilterBuilder();
    }

    public static GitLabGroupClusterAgentsFilterBuilder builder(final GitLabGroupClusterAgentsFilter from) {
        return new GitLabGroupClusterAgentsFilterBuilder()
                .hasVulnerabilities(from.hasVulnerabilities())
                .hasRemoteDevelopmentAgentConfig(from.hasRemoteDevelopmentAgentConfig())
                .hasWorkspacesAgentConfig(from.hasWorkspacesAgentConfig())
                .hasRemoteDevelopmentEnabled(from.hasRemoteDevelopmentEnabled());
    }

    public GitLabGroupClusterAgentsFilterBuilder hasVulnerabilities(final Boolean hasVulnerabilities) {
        this.hasVulnerabilities = hasVulnerabilities;
        return this;
    }

    public GitLabGroupClusterAgentsFilterBuilder hasRemoteDevelopmentAgentConfig(final Boolean hasRemoteDevelopmentAgentConfig) {
        this.hasRemoteDevelopmentAgentConfig = hasRemoteDevelopmentAgentConfig;
        return this;
    }

    public GitLabGroupClusterAgentsFilterBuilder hasWorkspacesAgentConfig(final Boolean hasWorkspacesAgentConfig) {
        this.hasWorkspacesAgentConfig = hasWorkspacesAgentConfig;
        return this;
    }

    public GitLabGroupClusterAgentsFilterBuilder hasRemoteDevelopmentEnabled(final Boolean hasRemoteDevelopmentEnabled) {
        this.hasRemoteDevelopmentEnabled = hasRemoteDevelopmentEnabled;
        return this;
    }

    public GitLabGroupClusterAgentsFilter build() {
        return new GitLabGroupClusterAgentsFilter(hasVulnerabilities, hasRemoteDevelopmentAgentConfig, hasWorkspacesAgentConfig, hasRemoteDevelopmentEnabled);
    }
}
