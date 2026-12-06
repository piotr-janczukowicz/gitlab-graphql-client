package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSetLicenseConfigurationSourceInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private GitLabSecurityPreferredLicenseSourceConfiguration source;

    private GitLabSetLicenseConfigurationSourceInputBuilder() {}

    public static GitLabSetLicenseConfigurationSourceInputBuilder builder() {
        return new GitLabSetLicenseConfigurationSourceInputBuilder();
    }

    public static GitLabSetLicenseConfigurationSourceInputBuilder builder(final GitLabSetLicenseConfigurationSourceInput from) {
        return new GitLabSetLicenseConfigurationSourceInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .source(from.source());
    }

    public GitLabSetLicenseConfigurationSourceInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSetLicenseConfigurationSourceInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabSetLicenseConfigurationSourceInputBuilder source(final GitLabSecurityPreferredLicenseSourceConfiguration source) {
        this.source = source;
        return this;
    }

    public GitLabSetLicenseConfigurationSourceInput build() {
        return new GitLabSetLicenseConfigurationSourceInput(clientMutationId, projectPath, source);
    }
}
