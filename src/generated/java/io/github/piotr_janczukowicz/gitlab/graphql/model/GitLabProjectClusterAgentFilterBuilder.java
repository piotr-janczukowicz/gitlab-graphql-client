package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectClusterAgentFilterBuilder {

    private Boolean hasVulnerabilities;
    private Boolean hasRemoteDevelopmentAgentConfig;
    private Boolean hasWorkspacesAgentConfig;
    private Boolean hasRemoteDevelopmentEnabled;

    private GitLabProjectClusterAgentFilterBuilder() {}

    public static GitLabProjectClusterAgentFilterBuilder builder() {
        return new GitLabProjectClusterAgentFilterBuilder();
    }

    public static GitLabProjectClusterAgentFilterBuilder builder(final GitLabProjectClusterAgentFilter from) {
        return new GitLabProjectClusterAgentFilterBuilder()
                .hasVulnerabilities(from.hasVulnerabilities())
                .hasRemoteDevelopmentAgentConfig(from.hasRemoteDevelopmentAgentConfig())
                .hasWorkspacesAgentConfig(from.hasWorkspacesAgentConfig())
                .hasRemoteDevelopmentEnabled(from.hasRemoteDevelopmentEnabled());
    }

    public GitLabProjectClusterAgentFilterBuilder hasVulnerabilities(final Boolean hasVulnerabilities) {
        this.hasVulnerabilities = hasVulnerabilities;
        return this;
    }

    public GitLabProjectClusterAgentFilterBuilder hasRemoteDevelopmentAgentConfig(final Boolean hasRemoteDevelopmentAgentConfig) {
        this.hasRemoteDevelopmentAgentConfig = hasRemoteDevelopmentAgentConfig;
        return this;
    }

    public GitLabProjectClusterAgentFilterBuilder hasWorkspacesAgentConfig(final Boolean hasWorkspacesAgentConfig) {
        this.hasWorkspacesAgentConfig = hasWorkspacesAgentConfig;
        return this;
    }

    public GitLabProjectClusterAgentFilterBuilder hasRemoteDevelopmentEnabled(final Boolean hasRemoteDevelopmentEnabled) {
        this.hasRemoteDevelopmentEnabled = hasRemoteDevelopmentEnabled;
        return this;
    }

    public GitLabProjectClusterAgentFilter build() {
        return new GitLabProjectClusterAgentFilter(hasVulnerabilities, hasRemoteDevelopmentAgentConfig, hasWorkspacesAgentConfig, hasRemoteDevelopmentEnabled);
    }
}
