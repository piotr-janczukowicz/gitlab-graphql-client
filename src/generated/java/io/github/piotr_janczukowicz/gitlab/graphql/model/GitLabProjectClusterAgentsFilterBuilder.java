package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectClusterAgentsFilterBuilder {

    private Boolean hasVulnerabilities;
    private Boolean hasRemoteDevelopmentAgentConfig;
    private Boolean hasWorkspacesAgentConfig;
    private Boolean hasRemoteDevelopmentEnabled;

    private GitLabProjectClusterAgentsFilterBuilder() {}

    public static GitLabProjectClusterAgentsFilterBuilder builder() {
        return new GitLabProjectClusterAgentsFilterBuilder();
    }

    public static GitLabProjectClusterAgentsFilterBuilder builder(final GitLabProjectClusterAgentsFilter from) {
        return new GitLabProjectClusterAgentsFilterBuilder()
                .hasVulnerabilities(from.hasVulnerabilities())
                .hasRemoteDevelopmentAgentConfig(from.hasRemoteDevelopmentAgentConfig())
                .hasWorkspacesAgentConfig(from.hasWorkspacesAgentConfig())
                .hasRemoteDevelopmentEnabled(from.hasRemoteDevelopmentEnabled());
    }

    public GitLabProjectClusterAgentsFilterBuilder hasVulnerabilities(final Boolean hasVulnerabilities) {
        this.hasVulnerabilities = hasVulnerabilities;
        return this;
    }

    public GitLabProjectClusterAgentsFilterBuilder hasRemoteDevelopmentAgentConfig(final Boolean hasRemoteDevelopmentAgentConfig) {
        this.hasRemoteDevelopmentAgentConfig = hasRemoteDevelopmentAgentConfig;
        return this;
    }

    public GitLabProjectClusterAgentsFilterBuilder hasWorkspacesAgentConfig(final Boolean hasWorkspacesAgentConfig) {
        this.hasWorkspacesAgentConfig = hasWorkspacesAgentConfig;
        return this;
    }

    public GitLabProjectClusterAgentsFilterBuilder hasRemoteDevelopmentEnabled(final Boolean hasRemoteDevelopmentEnabled) {
        this.hasRemoteDevelopmentEnabled = hasRemoteDevelopmentEnabled;
        return this;
    }

    public GitLabProjectClusterAgentsFilter build() {
        return new GitLabProjectClusterAgentsFilter(hasVulnerabilities, hasRemoteDevelopmentAgentConfig, hasWorkspacesAgentConfig, hasRemoteDevelopmentEnabled);
    }
}
