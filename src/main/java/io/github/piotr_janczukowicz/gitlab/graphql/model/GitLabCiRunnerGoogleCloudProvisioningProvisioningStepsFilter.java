package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabCiRunnerGoogleCloudProvisioningProvisioningStepsFilter(
        @Nullable String runnerToken) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code runnerToken} redacted
     */
    @Override
    public String toString() {
        return "GitLabCiRunnerGoogleCloudProvisioningProvisioningStepsFilter[runnerToken=<redacted>]";
    }
}
