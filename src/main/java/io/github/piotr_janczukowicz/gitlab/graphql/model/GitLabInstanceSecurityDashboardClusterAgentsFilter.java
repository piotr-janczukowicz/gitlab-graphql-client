package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitLabInstanceSecurityDashboardClusterAgentsFilter(
        @Nullable Boolean hasVulnerabilities,
        @Deprecated(since = "17.10") @Nullable Boolean hasRemoteDevelopmentAgentConfig,
        @Nullable Boolean hasWorkspacesAgentConfig,
        @Nullable Boolean hasRemoteDevelopmentEnabled) {}
