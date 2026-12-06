package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceSecurityDashboardClusterAgentsFilterBuilder {

    private Boolean hasVulnerabilities;
    private Boolean hasRemoteDevelopmentAgentConfig;
    private Boolean hasWorkspacesAgentConfig;
    private Boolean hasRemoteDevelopmentEnabled;

    private GitLabInstanceSecurityDashboardClusterAgentsFilterBuilder() {}

    public static GitLabInstanceSecurityDashboardClusterAgentsFilterBuilder builder() {
        return new GitLabInstanceSecurityDashboardClusterAgentsFilterBuilder();
    }

    public static GitLabInstanceSecurityDashboardClusterAgentsFilterBuilder builder(final GitLabInstanceSecurityDashboardClusterAgentsFilter from) {
        return new GitLabInstanceSecurityDashboardClusterAgentsFilterBuilder()
                .hasVulnerabilities(from.hasVulnerabilities())
                .hasRemoteDevelopmentAgentConfig(from.hasRemoteDevelopmentAgentConfig())
                .hasWorkspacesAgentConfig(from.hasWorkspacesAgentConfig())
                .hasRemoteDevelopmentEnabled(from.hasRemoteDevelopmentEnabled());
    }

    public GitLabInstanceSecurityDashboardClusterAgentsFilterBuilder hasVulnerabilities(final Boolean hasVulnerabilities) {
        this.hasVulnerabilities = hasVulnerabilities;
        return this;
    }

    public GitLabInstanceSecurityDashboardClusterAgentsFilterBuilder hasRemoteDevelopmentAgentConfig(final Boolean hasRemoteDevelopmentAgentConfig) {
        this.hasRemoteDevelopmentAgentConfig = hasRemoteDevelopmentAgentConfig;
        return this;
    }

    public GitLabInstanceSecurityDashboardClusterAgentsFilterBuilder hasWorkspacesAgentConfig(final Boolean hasWorkspacesAgentConfig) {
        this.hasWorkspacesAgentConfig = hasWorkspacesAgentConfig;
        return this;
    }

    public GitLabInstanceSecurityDashboardClusterAgentsFilterBuilder hasRemoteDevelopmentEnabled(final Boolean hasRemoteDevelopmentEnabled) {
        this.hasRemoteDevelopmentEnabled = hasRemoteDevelopmentEnabled;
        return this;
    }

    public GitLabInstanceSecurityDashboardClusterAgentsFilter build() {
        return new GitLabInstanceSecurityDashboardClusterAgentsFilter(hasVulnerabilities, hasRemoteDevelopmentAgentConfig, hasWorkspacesAgentConfig, hasRemoteDevelopmentEnabled);
    }
}
