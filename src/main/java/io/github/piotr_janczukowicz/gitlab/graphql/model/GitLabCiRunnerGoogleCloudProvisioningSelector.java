package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabCiRunnerGoogleCloudProvisioningSelector {

    @Nullable String projectSetupShellScript();

    <R extends @Nullable Object> List<R> provisioningSteps(
            String ephemeralMachineType,
            String region,
            String zone,
            GitLabCiRunnerGoogleCloudProvisioningProvisioningStepsFilter filter,
            Function<GitLabCiRunnerCloudProvisioningStepSelector, R> selection);

    <R extends @Nullable Object> List<R> provisioningSteps(
            String ephemeralMachineType,
            String region,
            String zone,
            Function<GitLabCiRunnerCloudProvisioningStepSelector, R> selection);
}
