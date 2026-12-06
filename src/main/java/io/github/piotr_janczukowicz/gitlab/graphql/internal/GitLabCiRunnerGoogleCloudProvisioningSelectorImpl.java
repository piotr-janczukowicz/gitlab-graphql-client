package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerCloudProvisioningStepSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerGoogleCloudProvisioningProvisioningStepsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerGoogleCloudProvisioningProvisioningStepsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerGoogleCloudProvisioningSelector;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCiRunnerGoogleCloudProvisioningSelectorImpl implements GitLabCiRunnerGoogleCloudProvisioningSelector {

    private final Cursor cursor;

    GitLabCiRunnerGoogleCloudProvisioningSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String projectSetupShellScript() {
        return cursor.scalar("projectSetupShellScript", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> provisioningSteps(
            final String ephemeralMachineType,
            final String region,
            final String zone,
            final GitLabCiRunnerGoogleCloudProvisioningProvisioningStepsFilter filter,
            final Function<GitLabCiRunnerCloudProvisioningStepSelector, R> selection) {
        requireNonNull(ephemeralMachineType, "ephemeralMachineType");
        requireNonNull(region, "region");
        requireNonNull(zone, "zone");
        requireNonNull(filter, "filter");
        return cursor.list(
                "provisioningSteps",
                child -> selection.apply(new GitLabCiRunnerCloudProvisioningStepSelectorImpl(child)),
                Argument.of("ephemeralMachineType", "GoogleCloudMachineType!", ephemeralMachineType),
                Argument.of("region", "GoogleCloudRegion!", region),
                Argument.of("runnerToken", "String", filter.runnerToken()),
                Argument.of("zone", "GoogleCloudZone!", zone));
    }

    @Override
    public <R extends @Nullable Object> List<R> provisioningSteps(
            final String ephemeralMachineType,
            final String region,
            final String zone,
            final Function<GitLabCiRunnerCloudProvisioningStepSelector, R> selection) {
        return provisioningSteps(
                ephemeralMachineType,
                region,
                zone,
                GitLabCiRunnerGoogleCloudProvisioningProvisioningStepsFilterBuilder.builder()
                        .build(),
                selection);
    }
}
