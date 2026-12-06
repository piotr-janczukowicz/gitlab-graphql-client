package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCiRunnerGoogleCloudProvisioningProvisioningStepsFilterBuilder {

    private String runnerToken;

    private GitLabCiRunnerGoogleCloudProvisioningProvisioningStepsFilterBuilder() {}

    public static GitLabCiRunnerGoogleCloudProvisioningProvisioningStepsFilterBuilder builder() {
        return new GitLabCiRunnerGoogleCloudProvisioningProvisioningStepsFilterBuilder();
    }

    public static GitLabCiRunnerGoogleCloudProvisioningProvisioningStepsFilterBuilder builder(final GitLabCiRunnerGoogleCloudProvisioningProvisioningStepsFilter from) {
        return new GitLabCiRunnerGoogleCloudProvisioningProvisioningStepsFilterBuilder()
                .runnerToken(from.runnerToken());
    }

    public GitLabCiRunnerGoogleCloudProvisioningProvisioningStepsFilterBuilder runnerToken(final String runnerToken) {
        this.runnerToken = runnerToken;
        return this;
    }

    public GitLabCiRunnerGoogleCloudProvisioningProvisioningStepsFilter build() {
        return new GitLabCiRunnerGoogleCloudProvisioningProvisioningStepsFilter(runnerToken);
    }
}
