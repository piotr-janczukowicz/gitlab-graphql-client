package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabCiRunnerGkeProvisioningProvisioningStepsFilterBuilder {

    private List<GitLabGoogleCloudNodePool> nodePools;

    private GitLabCiRunnerGkeProvisioningProvisioningStepsFilterBuilder() {}

    public static GitLabCiRunnerGkeProvisioningProvisioningStepsFilterBuilder builder() {
        return new GitLabCiRunnerGkeProvisioningProvisioningStepsFilterBuilder();
    }

    public static GitLabCiRunnerGkeProvisioningProvisioningStepsFilterBuilder builder(final GitLabCiRunnerGkeProvisioningProvisioningStepsFilter from) {
        return new GitLabCiRunnerGkeProvisioningProvisioningStepsFilterBuilder()
                .nodePools(from.nodePools());
    }

    public GitLabCiRunnerGkeProvisioningProvisioningStepsFilterBuilder nodePools(final List<GitLabGoogleCloudNodePool> nodePools) {
        this.nodePools = nodePools;
        return this;
    }

    public GitLabCiRunnerGkeProvisioningProvisioningStepsFilter build() {
        return new GitLabCiRunnerGkeProvisioningProvisioningStepsFilter(nodePools);
    }
}
